package cl.iacc.artmanager.view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

/**
 * Vista Principal de la aplicación.
 * Contiene el formulario de registro y la tabla de visualización.
 * No contiene lógica de negocio, solo componentes visuales.
 */
public class MainFrame extends JFrame {

    // Componentes del Formulario
    private JTextField txtId;
    private JTextField txtNombre;
    private JTextField txtAutor;
    private JTextField txtFecha; // Formato YYYY-MM-DD
    private JTextField txtEstilo;

    // Botones
    private JButton btnAgregar;
    private JButton btnActualizar;
    private JButton btnEliminar;
    private JButton btnLimpiar;

    // Tabla
    private JTable table;
    private DefaultTableModel tableModel;

    public MainFrame() {
        super("Gestor de Objetos de Arte - IACC");
        setSize(800, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Centrar ventana
        setLayout(new BorderLayout());

        initComponents();
    }

    private void initComponents() {
        // --- PANEL SUPERIOR (Título) ---
        JLabel lblTitle = new JLabel("Administración de Galería de Arte", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 20));
        lblTitle.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(lblTitle, BorderLayout.NORTH);

        // --- PANEL CENTRAL (Formulario y Tabla) ---
        JPanel centerPanel = new JPanel(new GridLayout(1, 2, 10, 10));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // 1. Panel Izquierdo: Formulario
        JPanel formPanel = new JPanel(new GridLayout(6, 2, 5, 5));
        formPanel.setBorder(BorderFactory.createTitledBorder("Datos de la Obra"));

        formPanel.add(new JLabel("ID (Auto):"));
        txtId = new JTextField();
        txtId.setEditable(false); // El ID no se edita manualmente
        formPanel.add(txtId);

        formPanel.add(new JLabel("Nombre Obra:"));
        txtNombre = new JTextField();
        formPanel.add(txtNombre);

        formPanel.add(new JLabel("Autor:"));
        txtAutor = new JTextField();
        formPanel.add(txtAutor);

        formPanel.add(new JLabel("Fecha (YYYY-MM-DD):"));
        txtFecha = new JTextField();
        formPanel.add(txtFecha);

        formPanel.add(new JLabel("Estilo Artístico:"));
        txtEstilo = new JTextField();
        formPanel.add(txtEstilo);

        // Espacio vacío para alinear
        formPanel.add(new JLabel("")); 
        
        // Panel de botones dentro del formulario
        JPanel buttonPanel = new JPanel(new FlowLayout());
        btnAgregar = new JButton("Guardar");
        btnActualizar = new JButton("Editar");
        btnEliminar = new JButton("Eliminar");
        btnLimpiar = new JButton("Limpiar");
        
        buttonPanel.add(btnAgregar);
        buttonPanel.add(btnActualizar);
        buttonPanel.add(btnEliminar);
        buttonPanel.add(btnLimpiar);

        // 2. Panel Derecho: Tabla
        String[] columnNames = {"ID", "Nombre", "Autor", "Fecha", "Estilo"};
        tableModel = new DefaultTableModel(columnNames, 0);
        table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);

        // Agregar paneles al centro
        JPanel leftContainer = new JPanel(new BorderLayout());
        leftContainer.add(formPanel, BorderLayout.CENTER);
        leftContainer.add(buttonPanel, BorderLayout.SOUTH);

        centerPanel.add(leftContainer);
        centerPanel.add(scrollPane);

        add(centerPanel, BorderLayout.CENTER);
    }

    // --- GETTERS (Para que el Controlador pueda acceder a los componentes) ---

    public JTextField getTxtId() { return txtId; }
    public JTextField getTxtNombre() { return txtNombre; }
    public JTextField getTxtAutor() { return txtAutor; }
    public JTextField getTxtFecha() { return txtFecha; }
    public JTextField getTxtEstilo() { return txtEstilo; }

    public JButton getBtnAgregar() { return btnAgregar; }
    public JButton getBtnActualizar() { return btnActualizar; }
    public JButton getBtnEliminar() { return btnEliminar; }
    public JButton getBtnLimpiar() { return btnLimpiar; }

    public JTable getTable() { return table; }
    public DefaultTableModel getTableModel() { return tableModel; }
}