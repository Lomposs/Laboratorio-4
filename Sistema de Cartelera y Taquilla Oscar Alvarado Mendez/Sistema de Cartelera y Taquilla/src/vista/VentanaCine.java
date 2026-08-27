package vista;

import modelo.FuncionPelicula;
import modelo.ProductoDulceria;
import modelo.TipoFormato;
import modelo.TipoProducto;
import servicio.CineServicio;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.util.Optional;

public class VentanaCine extends JFrame {

    private JPanel panelRaiz;
    private JPanel panelEncabezado;
    private JLabel lblTitulo;
    private JTabbedPane tabPrincipal;
    private JPanel tabCartelera;
    private JPanel tabDulceria;
    private JPanel pnlFormPelicula;

    private JTextField textCodigo;
    private JTextField textDuracion;
    private JComboBox<TipoFormato> cbxFormato;
    private JTextField textTitulo;
    private JTextField txtPrecio;
    private JTextField txtCapacidad;
    private JTextField txtSala;

    private JScrollPane pniTablaCartelera;
    private JTextArea txaCartelera;

    private JButton bbnregistrarFuncion;
    private JButton bbnmostrarCatalogo;
    private JButton bbnvenderBoletos;
    private JButton bbnaplicarPromocion;

    private JButton btnRegistrarDulceria;
    private JButton btnMostrarCatalogoDukceria;
    private JButton btnVenderDulceria;
    private JButton btnPromoDulceria;

    private JTextField txtCodDulceria;
    private JTextField txtNomDulceria;
    private JComboBox<TipoProducto> cbxTipoDulceria;
    private JTextField txtPrecioDulceria;

    private JPanel txaDulceria;
    private JTextArea textArea1;

    private final CineServicio cineServicio =
            new CineServicio();


    public VentanaCine() {

        setTitle("NovaCinema - Gestión de Cine");

        setContentPane(panelRaiz);

        setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE
        );

        setSize(900, 650);

        setLocationRelativeTo(null);


        cbxFormato.setModel(
                new DefaultComboBoxModel<>(
                        TipoFormato.values()
                )
        );


        cbxTipoDulceria.setModel(
                new DefaultComboBoxModel<>(
                        TipoProducto.values()
                )
        );


        configurarEventos();
    }


    private void configurarEventos() {


        // ========================================================
        // REGISTRAR FUNCIÓN
        // ========================================================

        bbnregistrarFuncion.addActionListener(e -> {

            try {

                String codigo =
                        textCodigo.getText().trim();

                String titulo =
                        textTitulo.getText().trim();

                int duracion =
                        Integer.parseInt(
                                textDuracion.getText().trim()
                        );

                int sala =
                        Integer.parseInt(
                                txtSala.getText().trim()
                        );

                int capacidad =
                        Integer.parseInt(
                                txtCapacidad.getText().trim()
                        );

                double precio =
                        Double.parseDouble(
                                txtPrecio.getText().trim()
                        );

                TipoFormato formato =
                        (TipoFormato)
                                cbxFormato.getSelectedItem();


                FuncionPelicula pelicula =
                        new FuncionPelicula(
                                codigo,
                                titulo,
                                formato,
                                precio,
                                capacidad,
                                duracion,
                                sala
                        );


                cineServicio.registrarPelicula(
                        pelicula
                );


            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(
                        this,
                        "Revise los campos numéricos.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        });


        // ========================================================
        // VENDER BOLETO
        // ========================================================

        bbnvenderBoletos.addActionListener(e -> {

            String codigo =
                    JOptionPane.showInputDialog(
                            this,
                            "Ingrese el código de la función"
                    );


            if (codigo == null ||
                    codigo.isBlank()) {

                return;
            }


            Optional<FuncionPelicula> resultado =
                    cineServicio.buscarPelicula(
                            codigo.trim()
                    );


            if (resultado.isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "No se encontró una función con el código"
                                + codigo,
                        "Sin Resultados",
                        JOptionPane.WARNING_MESSAGE
                );

                return;
            }


            FuncionPelicula pelicula =
                    resultado.get();


            String textoCantidad =
                    JOptionPane.showInputDialog(
                            this,
                            "Película: "
                                    + pelicula.getNombre()
                                    + "\nButacas Disponibles: "
                                    + pelicula.getAsientosDisponibles()
                                    + "\n\nCantidad de Boletos: "
                    );


            if (textoCantidad == null ||
                    textoCantidad.isBlank()) {

                return;
            }


            try {

                int cantidad =
                        Integer.parseInt(
                                textoCantidad.trim()
                        );


                Double total =
                        cineServicio.venderBoletos(
                                codigo.trim(),
                                cantidad
                        );


                if (total == null) {

                    JOptionPane.showMessageDialog(
                            this,
                            "No se pudo realizar la venta \n"
                                    + "Verifique la cantidad y las butacas disponibles.",
                            "Venta no realizada",
                            JOptionPane.WARNING_MESSAGE
                    );

                    return;
                }


                JOptionPane.showMessageDialog(
                        this,
                        String.format(
                                "Venta realizada correctamente."
                                        + "\n\nPelícula: %s"
                                        + "\n\n Boletos: %d"
                                        + "\nTotal: $%.2f",
                                pelicula.getNombre(),
                                cantidad,
                                total
                        ),
                        "Taquilla",
                        JOptionPane.INFORMATION_MESSAGE
                );


                actualizarCartelera();


            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(
                        this,
                        "Deme ingresar una cantidad valida",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }

        });


        // ========================================================
        // REGISTRAR DULCERÍA
        // ========================================================

        btnRegistrarDulceria.addActionListener(e -> {

            try {

                String codigo =
                        txtCodDulceria.getText().trim();

                String nombre =
                        txtNomDulceria.getText().trim();

                double precio =
                        Double.parseDouble(
                                txtPrecioDulceria.getText().trim()
                        );

                TipoProducto tipo =
                        (TipoProducto)
                                cbxTipoDulceria.getSelectedItem();


                ProductoDulceria producto =
                        new ProductoDulceria(
                                codigo,
                                nombre,
                                tipo,
                                precio
                        );


                cineServicio.registrarProducto(producto);

                actualizarDulceria();

                limpiarCamposDulceria();


            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(
                        this,
                        "Ingrese un precio Valido",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        });


        // ========================================================
        // VENDER DULCERÍA
        // ========================================================

        btnVenderDulceria.addActionListener(e -> {

            String codigo =
                    JOptionPane.showInputDialog(
                            this,
                            "Ingrese el codigo del producto o combo"
                    );


            if (codigo == null ||
                    codigo.isBlank()) {

                return;
            }


            Optional<ProductoDulceria> resultados =
                    cineServicio.buscarProducto(
                            codigo.trim()
                    );


            if (resultados.isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "No se encontro un producto con el codigo "
                                + codigo,
                        "Sin resultados",
                        JOptionPane.WARNING_MESSAGE
                );

                return;
            }


            ProductoDulceria producto =
                    resultados.get();


            String textoCantidad =
                    JOptionPane.showInputDialog(
                            this,
                            "Producto: "
                                    + producto.getNombre()
                                    + "\nTipo: "
                                    + producto.getCategoria()
                                    + "\nPrecio: "
                                    + String.format(
                                    "%.2f",
                                    producto.calcularPrecio()
                            )
                                    + "\nCantidad: "
                    );


            if (textoCantidad == null ||
                    textoCantidad.isBlank()) {

                return;
            }


            try {

                int cantidad =
                        Integer.parseInt(
                                textoCantidad.trim()
                        );


                Double total =
                        cineServicio.venderProducto(
                                codigo.trim(),
                                cantidad
                        );


                if (total == null) {

                    JOptionPane.showMessageDialog(
                            this,
                            "No se pudo realizar la venta.\nVerifique la cantidad.",
                            "Error",
                            JOptionPane.ERROR_MESSAGE
                    );
                } else {

                    JOptionPane.showMessageDialog(
                            this,
                            String.format(
                                    "Venta realizada correctamente.\n\nProducto: %s\nCantidad: %d\nTotal: $%.2f",
                                    producto.getNombre(),
                                    cantidad,
                                    total
                            ),
                            "Dulcería",
                            JOptionPane.INFORMATION_MESSAGE
                    );

                    actualizarDulceria();
                }


            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(
                        this,
                        "Ingrese una cantidad válida",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }

        });

        // ========================================================
        // MOSTRAR CATÁLOGO CARTELERA
        // ========================================================

        bbnmostrarCatalogo.addActionListener(e -> actualizarCartelera());


        // ========================================================
        // APLICAR PROMOCIÓN CARTELERA
        // ========================================================

        bbnaplicarPromocion.addActionListener(e -> {
            if (cineServicio.obtenerCartelera().isEmpty()) {
                JOptionPane.showMessageDialog(
                        this,
                        "No hay funciones registradas.",
                        "Sin funciones",
                        JOptionPane.WARNING_MESSAGE
                );
                return;
            }

            StringBuilder sb = new StringBuilder("Funciones con descuento del 20%:\n\n");
            for (FuncionPelicula pelicula : cineServicio.obtenerCartelera()) {
                Double descuento = cineServicio.aplicarDescuentoPelicula(pelicula);
                sb.append(String.format("%s - Precio original: $%.2f | Con descuento: $%.2f\n",
                        pelicula.getNombre(),
                        pelicula.calcularPrecio(),
                        descuento));
            }
            JOptionPane.showMessageDialog(
                    this,
                    sb.toString(),
                    "Promociones - Cartelera",
                    JOptionPane.INFORMATION_MESSAGE
            );
        });


        // ========================================================
        // MOSTRAR CATÁLOGO DULCERÍA
        // ========================================================

        btnMostrarCatalogoDukceria.addActionListener(e -> actualizarDulceria());


        // ========================================================
        // APLICAR PROMOCIÓN DULCERÍA
        // ========================================================

        btnPromoDulceria.addActionListener(e -> {
            if (cineServicio.obtenerDulceria().isEmpty()) {
                JOptionPane.showMessageDialog(
                        this,
                        "No hay productos registrados.",
                        "Sin productos",
                        JOptionPane.WARNING_MESSAGE
                );
                return;
            }

            StringBuilder sb = new StringBuilder("Productos con descuento del 10%:\n\n");
            for (ProductoDulceria producto : cineServicio.obtenerDulceria()) {
                Double descuento = cineServicio.aplicarDescuentoDulceria(producto);
                sb.append(String.format("%s - Precio original: $%.2f | Con descuento: $%.2f\n",
                        producto.getNombre(),
                        producto.calcularPrecio(),
                        descuento));
            }
            JOptionPane.showMessageDialog(
                    this,
                    sb.toString(),
                    "Promociones - Dulcería",
                    JOptionPane.INFORMATION_MESSAGE
            );
        });

    }

    private void actualizarCartelera() {
        StringBuilder sb = new StringBuilder();
        if (cineServicio.obtenerCartelera().isEmpty()) {
            sb.append("No hay funciones registradas.");
        } else {
            for (FuncionPelicula pelicula : cineServicio.obtenerCartelera()) {
                sb.append(pelicula.getDetalle()).append("\n\n");
            }
        }
        txaCartelera.setText(sb.toString());
    }

    private void actualizarDulceria() {
        StringBuilder sb = new StringBuilder();
        if (cineServicio.obtenerDulceria().isEmpty()) {
            sb.append("No hay productos registrados.");
        } else {
            for (ProductoDulceria producto : cineServicio.obtenerDulceria()) {
                sb.append(producto.getDetalle()).append("\n\n");
            }
        }
        textArea1.setText(sb.toString());
    }

    private void limpiarCamposDulceria() {
        txtCodDulceria.setText("");
        txtNomDulceria.setText("");
        txtPrecioDulceria.setText("");
        cbxTipoDulceria.setSelectedIndex(0);
    }

}
}