package gui;

import com.github.lgooddatepicker.components.DateTimePicker;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class Vista extends JFrame{  //ACRODARSE QUE EXTIENDE DE JFRAME
    JTabbedPane tabbedPane1;
    JPanel panel1;
    private final static String TITULO_FRAME="Tienda Invierno";

    //ARTICULOS
    JPanel JPanelArticulos;
    JTextField txtNombreArticulo;
    JTextField txtCodigoDelProducto;
    JTextField txtPrecioArticulo;
    JComboBox categoriaCMB;
    JButton btnAnadirArticulo;
    JButton btnModificarArticulo;
    JButton btnEliminarArticulo;
    JTable articulosTabla;

    //MARCAS
    JPanel JPanelMarcas;
    JTextField txtNombreMarca;
    DateTimePicker fechaDeAlta;
    JComboBox paisCMB;
    DateTimePicker fechaFundacionMarca;
    JTextField txtWeb;
    JTextField txtContactoMarcas;
    JButton btnAnadirMarca;
    JButton btnModificarMarca;
    JButton btnEliminarMarca;
    JTable marcasTabla;

    //CLIENTES
    JPanel JPanelClientes;
    JTextField txtNombreCliente;
    JTextField txtApellidos;
    JTextField txtDNI;
    DateTimePicker fechaNacimientoCliente;
    JComboBox nivelClienteCMB;
    JButton btnAnadirCliente;
    JButton btnModificarCliente;
    JButton btnEliminarCliente;
    JTable clienteTabla;

    //DEFAULT TABLE MODEL
    DefaultTableModel dtmArticulos;
    DefaultTableModel dtmMarca;
    DefaultTableModel dtmClientes;

    //Item Menu
    JMenuItem itemConectar;
    JMenuItem itemDesconectar;
    JMenuItem itemSalir;
    OptionDialog optionDialog;

    public Vista() {
        super(TITULO_FRAME);
        initFrame();
    }

    private void initFrame() {
        this.setContentPane(panel1);    //IMPORTANTE PONER EL THIS
        this.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        this.setSize(new Dimension(this.getWidth()+600, this.getHeight()+450));
        this.setLocationRelativeTo(null);
        this.setVisible(true);
        setMenu();
    }

    private void setMenu(){
        JMenuBar barra = new JMenuBar();
        JMenu menu = new JMenu("OPCIONES");

        itemConectar = new JMenuItem("Conectar");
        itemConectar.setActionCommand("Conectar");

        itemDesconectar = new JMenuItem("Desconectar");
        itemDesconectar = new JMenuItem("Desconectar");

        itemSalir = new JMenuItem("Salir");
        itemSalir.setActionCommand("Salir");

        menu.add(itemConectar);
        menu.add(itemDesconectar);
        menu.add(itemSalir);
        barra.add(menu);
        barra.add(Box.createHorizontalGlue());
        this.setJMenuBar(barra);
    }

    private void setDefaultTableModels(){
        this.dtmArticulos = new DefaultTableModel();
        this.articulosTabla.setModel(dtmArticulos);

        this.dtmMarca = new DefaultTableModel();
        this.marcasTabla.setModel(dtmMarca);

        this.dtmClientes = new DefaultTableModel();
        this.clienteTabla.setModel(dtmClientes);
    }
}
