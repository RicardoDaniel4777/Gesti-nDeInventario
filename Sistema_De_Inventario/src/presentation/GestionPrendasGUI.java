package presentation;

import business.PrendaBusiness;
import entity.Prenda;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.util.List;

public class GestionPrendasGUI extends JFrame {
    private PrendaBusiness prendaBusiness;
    private JTable tablaPrendas;
    private DefaultTableModel modeloTabla;
    
    // Campos del formulario
    private JTextField txtNombre, txtTalla, txtColor, txtPrecio, txtStock;
    private JComboBox<String> cbCategoria, cbCriteriosBusqueda;
    private JTextField txtBusqueda;
    
    private int idPrendaSeleccionada = -1;
    
    // Paleta de colores moderna
    private final Color COLOR_PRIMARY = new Color(79, 70, 229);      // Índigo moderno
    private final Color COLOR_PRIMARY_DARK = new Color(67, 56, 202); // Índigo oscuro
    private final Color COLOR_SECONDARY = new Color(236, 72, 153);   // Rosa vibrante
    private final Color COLOR_SUCCESS = new Color(16, 185, 129);     // Verde esmeralda
    private final Color COLOR_DANGER = new Color(239, 68, 68);       // Rojo moderno
    private final Color COLOR_WARNING = new Color(245, 158, 11);     // Ámbar
    private final Color COLOR_BG_LIGHT = new Color(248, 250, 252);   // Gris muy claro
    private final Color COLOR_BG_CARD = Color.WHITE;
    private final Color COLOR_TEXT_PRIMARY = new Color(30, 41, 59);  // Gris oscuro
    private final Color COLOR_TEXT_SECONDARY = new Color(100, 116, 139);
    private final Color COLOR_BORDER = new Color(226, 232, 240);

    public GestionPrendasGUI() {
        prendaBusiness = new PrendaBusiness();
        inicializarComponentes();
        cargarDatos();
    }

    private void inicializarComponentes() {
        setTitle("Sistema de Gestión de Prendas");
        setSize(1200, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(0, 0));
        
        // Fondo general
        getContentPane().setBackground(COLOR_BG_LIGHT);

        // Panel principal con margen
        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBackground(COLOR_BG_LIGHT);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Header
        mainPanel.add(crearHeader(), BorderLayout.NORTH);

        // Panel central con formulario y tabla
        JPanel centerPanel = new JPanel(new BorderLayout(15, 15));
        centerPanel.setBackground(COLOR_BG_LIGHT);
        centerPanel.add(crearPanelFormulario(), BorderLayout.NORTH);
        centerPanel.add(crearPanelTabla(), BorderLayout.CENTER);
        mainPanel.add(centerPanel, BorderLayout.CENTER);

        // Panel inferior - Búsqueda
        mainPanel.add(crearPanelBusqueda(), BorderLayout.SOUTH);
        
        add(mainPanel);
        setLocationRelativeTo(null);
    }
    
    private JPanel crearHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(COLOR_PRIMARY);
        header.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));
        
        // Título principal
        JLabel lblTitulo = new JLabel("👕 Gestión de Prendas");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 28));
        lblTitulo.setForeground(Color.WHITE);
        
        // Subtítulo
        JLabel lblSubtitulo = new JLabel("Sistema de administración de inventario");
        lblSubtitulo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblSubtitulo.setForeground(new Color(224, 231, 255));
        
        JPanel titlePanel = new JPanel(new GridLayout(2, 1, 0, 5));
        titlePanel.setBackground(COLOR_PRIMARY);
        titlePanel.add(lblTitulo);
        titlePanel.add(lblSubtitulo);
        
        header.add(titlePanel, BorderLayout.WEST);
        
        // Esquinas redondeadas simuladas con borde
        header.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createEmptyBorder(0, 0, 10, 0),
            BorderFactory.createCompoundBorder(
                new RoundedBorder(15, COLOR_PRIMARY),
                BorderFactory.createEmptyBorder(20, 25, 20, 25)
            )
        ));
        
        return header;
    }

    private JPanel crearPanelFormulario() {
        JPanel containerPanel = new JPanel(new BorderLayout());
        containerPanel.setBackground(COLOR_BG_LIGHT);
        
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(COLOR_BG_CARD);
        panel.setBorder(BorderFactory.createCompoundBorder(
            new RoundedBorder(15, COLOR_BORDER),
            BorderFactory.createEmptyBorder(25, 30, 25, 30)
        ));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 10, 8, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Título de la sección
        JLabel lblTituloSeccion = new JLabel("✏️ Registro/Edición de Prendas");
        lblTituloSeccion.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTituloSeccion.setForeground(COLOR_PRIMARY);
        gbc.gridx = 0; gbc.gridy = 0;
        gbc.gridwidth = 4;
        gbc.insets = new Insets(0, 0, 20, 0);
        panel.add(lblTituloSeccion, gbc);
        
        gbc.gridwidth = 1;
        gbc.insets = new Insets(8, 10, 8, 10);

        // Fila 1
        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(crearLabel("Nombre:", true), gbc);
        gbc.gridx = 1;
        txtNombre = crearTextField();
        panel.add(txtNombre, gbc);

        gbc.gridx = 2;
        panel.add(crearLabel("Categoría:", true), gbc);
        gbc.gridx = 3;
        cbCategoria = crearComboBox(new String[]{"Camisetas", "Pantalones", "Vestidos", "Chaquetas", "Zapatos"});
        cbCategoria.setEditable(true);
        panel.add(cbCategoria, gbc);

        // Fila 2
        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(crearLabel("Talla:", true), gbc);
        gbc.gridx = 1;
        txtTalla = crearTextField();
        panel.add(txtTalla, gbc);

        gbc.gridx = 2;
        panel.add(crearLabel("Color:", true), gbc);
        gbc.gridx = 3;
        txtColor = crearTextField();
        panel.add(txtColor, gbc);

        // Fila 3
        gbc.gridx = 0; gbc.gridy = 3;
        panel.add(crearLabel("Precio ($):", true), gbc);
        gbc.gridx = 1;
        txtPrecio = crearTextField();
        panel.add(txtPrecio, gbc);

        gbc.gridx = 2;
        panel.add(crearLabel("Stock:", true), gbc);
        gbc.gridx = 3;
        txtStock = crearTextField();
        panel.add(txtStock, gbc);

        // Fila 4 - Botones
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 0));
        panelBotones.setBackground(COLOR_BG_CARD);
        
        JButton btnRegistrar = crearBoton("➕ Registrar", COLOR_SUCCESS);
        btnRegistrar.addActionListener(e -> registrarPrenda());
        panelBotones.add(btnRegistrar);

        JButton btnEditar = crearBoton("💾 Guardar Cambios", COLOR_PRIMARY);
        btnEditar.addActionListener(e -> editarPrenda());
        panelBotones.add(btnEditar);

        JButton btnLimpiar = crearBoton("🔄 Limpiar", COLOR_TEXT_SECONDARY);
        btnLimpiar.addActionListener(e -> limpiarFormulario());
        panelBotones.add(btnLimpiar);

        gbc.gridx = 0; gbc.gridy = 4;
        gbc.gridwidth = 4;
        gbc.insets = new Insets(20, 0, 0, 0);
        panel.add(panelBotones, gbc);

        containerPanel.add(panel, BorderLayout.CENTER);
        return containerPanel;
    }
    
    private JLabel crearLabel(String texto, boolean negrita) {
        JLabel label = new JLabel(texto);
        label.setFont(new Font("Segoe UI", negrita ? Font.BOLD : Font.PLAIN, 13));
        label.setForeground(COLOR_TEXT_PRIMARY);
        return label;
    }
    
    private JTextField crearTextField() {
        JTextField textField = new JTextField(15);
        textField.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        textField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(COLOR_BORDER, 1),
            BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));
        
        // Efecto focus
        textField.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                textField.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(COLOR_PRIMARY, 2),
                    BorderFactory.createEmptyBorder(7, 11, 7, 11)
                ));
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                textField.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(COLOR_BORDER, 1),
                    BorderFactory.createEmptyBorder(8, 12, 8, 12)
                ));
            }
        });
        
        return textField;
    }
    
    private JComboBox<String> crearComboBox(String[] items) {
        JComboBox<String> combo = new JComboBox<>(items);
        combo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        combo.setBackground(Color.WHITE);
        combo.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(COLOR_BORDER, 1),
            BorderFactory.createEmptyBorder(5, 8, 5, 8)
        ));
        return combo;
    }
    
    private JButton crearBoton(String texto, Color color) {
        JButton btn = new JButton(texto);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setForeground(Color.WHITE);
        btn.setBackground(color);
        btn.setBorder(BorderFactory.createEmptyBorder(10, 25, 10, 25));
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        // Efecto hover
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn.setBackground(color.darker());
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn.setBackground(color);
            }
        });
        
        return btn;
    }

    private JPanel crearPanelTabla() {
        JPanel containerPanel = new JPanel(new BorderLayout());
        containerPanel.setBackground(COLOR_BG_LIGHT);
        
        JPanel panel = new JPanel(new BorderLayout(0, 15));
        panel.setBackground(COLOR_BG_CARD);
        panel.setBorder(BorderFactory.createCompoundBorder(
            new RoundedBorder(15, COLOR_BORDER),
            BorderFactory.createEmptyBorder(25, 30, 25, 30)
        ));

        // Título de la sección
        JLabel lblTituloSeccion = new JLabel("📋 Listado de Prendas");
        lblTituloSeccion.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTituloSeccion.setForeground(COLOR_PRIMARY);
        panel.add(lblTituloSeccion, BorderLayout.NORTH);

        String[] columnas = {"ID", "Nombre", "Categoría", "Talla", "Color", "Precio", "Stock"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tablaPrendas = new JTable(modeloTabla);
        tablaPrendas.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tablaPrendas.setRowHeight(35);
        tablaPrendas.setGridColor(COLOR_BORDER);
        tablaPrendas.setSelectionBackground(new Color(224, 231, 255));
        tablaPrendas.setSelectionForeground(COLOR_TEXT_PRIMARY);
        tablaPrendas.setShowVerticalLines(true);
        tablaPrendas.setShowHorizontalLines(true);
        
        // Estilo del header
        JTableHeader header = tablaPrendas.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 13));
        header.setBackground(COLOR_PRIMARY);
        header.setForeground(Color.WHITE);
        header.setPreferredSize(new Dimension(header.getWidth(), 40));
        header.setBorder(BorderFactory.createEmptyBorder());
        
        // Centrar contenido de ciertas columnas
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        tablaPrendas.getColumnModel().getColumn(0).setCellRenderer(centerRenderer); // ID
        tablaPrendas.getColumnModel().getColumn(3).setCellRenderer(centerRenderer); // Talla
        tablaPrendas.getColumnModel().getColumn(6).setCellRenderer(centerRenderer); // Stock
        
        // Renderer para el precio
        DefaultTableCellRenderer precioRenderer = new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                setHorizontalAlignment(JLabel.RIGHT);
                setFont(new Font("Segoe UI", Font.BOLD, 13));
                if (!isSelected) {
                    setForeground(COLOR_SUCCESS);
                }
                return c;
            }
        };
        tablaPrendas.getColumnModel().getColumn(5).setCellRenderer(precioRenderer);
        
        // Ajustar anchos de columnas
        tablaPrendas.getColumnModel().getColumn(0).setPreferredWidth(50);  // ID
        tablaPrendas.getColumnModel().getColumn(1).setPreferredWidth(200); // Nombre
        tablaPrendas.getColumnModel().getColumn(3).setPreferredWidth(80);  // Talla
        tablaPrendas.getColumnModel().getColumn(4).setPreferredWidth(100); // Color
        tablaPrendas.getColumnModel().getColumn(5).setPreferredWidth(100); // Precio
        tablaPrendas.getColumnModel().getColumn(6).setPreferredWidth(80);  // Stock
        
        tablaPrendas.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                cargarPrendaSeleccionada();
            }
        });

        JScrollPane scrollPane = new JScrollPane(tablaPrendas);
        scrollPane.setBorder(BorderFactory.createLineBorder(COLOR_BORDER, 1));
        scrollPane.getViewport().setBackground(Color.WHITE);
        panel.add(scrollPane, BorderLayout.CENTER);

        // Botón eliminar
        JPanel panelBoton = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panelBoton.setBackground(COLOR_BG_CARD);
        JButton btnEliminar = crearBoton("🗑️ Eliminar Prenda Seleccionada", COLOR_DANGER);
        btnEliminar.addActionListener(e -> eliminarPrenda());
        panelBoton.add(btnEliminar);
        panel.add(panelBoton, BorderLayout.SOUTH);

        containerPanel.add(panel);
        return containerPanel;
    }

    private JPanel crearPanelBusqueda() {
        JPanel containerPanel = new JPanel(new BorderLayout());
        containerPanel.setBackground(COLOR_BG_LIGHT);
        
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 0));
        panel.setBackground(COLOR_BG_CARD);
        panel.setBorder(BorderFactory.createCompoundBorder(
            new RoundedBorder(15, COLOR_BORDER),
            BorderFactory.createEmptyBorder(20, 30, 20, 30)
        ));

        // Icono y label
        JLabel lblIcono = new JLabel("🔍");
        lblIcono.setFont(new Font("Segoe UI", Font.PLAIN, 20));
        panel.add(lblIcono);
        
        JLabel lblBuscar = new JLabel("Buscar por:");
        lblBuscar.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblBuscar.setForeground(COLOR_TEXT_PRIMARY);
        panel.add(lblBuscar);
        
        cbCriteriosBusqueda = crearComboBox(new String[]{"nombre", "categoria", "talla", "color"});
        panel.add(cbCriteriosBusqueda);

        txtBusqueda = crearTextField();
        txtBusqueda.setPreferredSize(new Dimension(250, txtBusqueda.getPreferredSize().height));
        panel.add(txtBusqueda);

        JButton btnBuscar = crearBoton("🔎 Buscar", COLOR_PRIMARY);
        btnBuscar.addActionListener(e -> buscarPrendas());
        panel.add(btnBuscar);

        JButton btnMostrarTodas = crearBoton("📑 Mostrar Todas", COLOR_WARNING);
        btnMostrarTodas.addActionListener(e -> cargarDatos());
        panel.add(btnMostrarTodas);

        containerPanel.add(panel);
        return containerPanel;
    }
    
    // Clase para bordes redondeados
    class RoundedBorder implements javax.swing.border.Border {
        private int radius;
        private Color color;
        
        RoundedBorder(int radius, Color color) {
            this.radius = radius;
            this.color = color;
        }
        
        public Insets getBorderInsets(Component c) {
            return new Insets(this.radius/2, this.radius/2, this.radius/2, this.radius/2);
        }
        
        public boolean isBorderOpaque() {
            return false;
        }
        
        public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(color);
            g2.drawRoundRect(x, y, width - 1, height - 1, radius, radius);
        }
    }

    private void registrarPrenda() {
        String resultado = prendaBusiness.registrarPrenda(
            txtNombre.getText(),
            (String) cbCategoria.getSelectedItem(),
            txtTalla.getText(),
            txtColor.getText(),
            txtPrecio.getText(),
            txtStock.getText()
        );

        if ("OK".equals(resultado)) {
            mostrarMensajeExito("✅ Prenda registrada exitosamente");
            limpiarFormulario();
            cargarDatos();
        } else {
            mostrarMensajeError(resultado);
        }
    }

    private void editarPrenda() {
        if (idPrendaSeleccionada == -1) {
            mostrarMensajeAdvertencia("⚠️ Seleccione una prenda para editar");
            return;
        }

        int stock;
        try {
            stock = Integer.parseInt(txtStock.getText());
        } catch (NumberFormatException e) {
            mostrarMensajeError("El stock debe ser un número válido");
            return;
        }

        String resultado = prendaBusiness.editarPrenda(
            idPrendaSeleccionada,
            txtNombre.getText(),
            (String) cbCategoria.getSelectedItem(),
            txtTalla.getText(),
            txtColor.getText(),
            txtPrecio.getText(),
            stock
        );

        if ("OK".equals(resultado)) {
            mostrarMensajeExito("✅ Prenda actualizada correctamente");
            limpiarFormulario();
            cargarDatos();
        } else {
            mostrarMensajeError(resultado);
        }
    }

    private void eliminarPrenda() {
        int fila = tablaPrendas.getSelectedRow();
        if (fila == -1) {
            mostrarMensajeAdvertencia("⚠️ Seleccione una prenda para eliminar");
            return;
        }

        int id = (int) modeloTabla.getValueAt(fila, 0);
        
        // Diálogo de confirmación personalizado
        UIManager.put("OptionPane.background", COLOR_BG_CARD);
        UIManager.put("Panel.background", COLOR_BG_CARD);
        UIManager.put("OptionPane.messageForeground", COLOR_TEXT_PRIMARY);
        
        int confirmacion = JOptionPane.showConfirmDialog(
            this,
            "¿Está seguro de eliminar esta prenda?\n\nEsta acción no se puede deshacer.",
            "🗑️ Confirmar eliminación",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE
        );

        if (confirmacion == JOptionPane.YES_OPTION) {
            String resultado = prendaBusiness.eliminarPrenda(id);
            if ("OK".equals(resultado)) {
                mostrarMensajeExito("✅ Prenda eliminada correctamente");
                limpiarFormulario();
                cargarDatos();
            } else {
                mostrarMensajeError(resultado);
            }
        }
    }

    private void buscarPrendas() {
        String criterio = (String) cbCriteriosBusqueda.getSelectedItem();
        String valor = txtBusqueda.getText();

        List<Prenda> resultados = prendaBusiness.buscarPrendas(criterio, valor);
        
        if (resultados.isEmpty()) {
            mostrarMensajeInfo("ℹ️ No se encontraron prendas que coincidan con la búsqueda");
        }
        
        actualizarTabla(resultados);
    }
    
    // Métodos para mostrar mensajes estilizados
    private void mostrarMensajeExito(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Éxito", JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void mostrarMensajeError(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Error", JOptionPane.ERROR_MESSAGE);
    }
    
    private void mostrarMensajeAdvertencia(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Advertencia", JOptionPane.WARNING_MESSAGE);
    }
    
    private void mostrarMensajeInfo(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Información", JOptionPane.INFORMATION_MESSAGE);
    }

    private void cargarDatos() {
        List<Prenda> prendas = prendaBusiness.listarPrendas();
        actualizarTabla(prendas);
    }

    private void actualizarTabla(List<Prenda> prendas) {
        modeloTabla.setRowCount(0);
        for (Prenda p : prendas) {
            modeloTabla.addRow(new Object[]{
                p.getId(),
                p.getNombre(),
                p.getCategoria(),
                p.getTalla(),
                p.getColor(),
                String.format("$%.2f", p.getPrecio()),
                p.getStock()
            });
        }
    }

    private void cargarPrendaSeleccionada() {
        int fila = tablaPrendas.getSelectedRow();
        if (fila != -1) {
            idPrendaSeleccionada = (int) modeloTabla.getValueAt(fila, 0);
            Prenda prenda = prendaBusiness.obtenerPrenda(idPrendaSeleccionada);
            
            if (prenda != null) {
                txtNombre.setText(prenda.getNombre());
                cbCategoria.setSelectedItem(prenda.getCategoria());
                txtTalla.setText(prenda.getTalla());
                txtColor.setText(prenda.getColor());
                txtPrecio.setText(String.valueOf(prenda.getPrecio()));
                txtStock.setText(String.valueOf(prenda.getStock()));
            }
        }
    }

    private void limpiarFormulario() {
        txtNombre.setText("");
        cbCategoria.setSelectedIndex(0);
        txtTalla.setText("");
        txtColor.setText("");
        txtPrecio.setText("");
        txtStock.setText("");
        idPrendaSeleccionada = -1;
        tablaPrendas.clearSelection();
    }

    public static void main(String[] args) {
        // Configurar Look and Feel del sistema
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        SwingUtilities.invokeLater(() -> {
            new GestionPrendasGUI().setVisible(true);
        });
    }
}