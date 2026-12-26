package gui;

import base.enums.CategoriaArticulo;
import base.enums.NivelCliente;
import base.enums.PaisMarca;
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

    //OptionDialog
    JDialog adminPasswordDialog;
    JButton btnValidar;
    JPasswordField adminPassword;

    public Vista() {
        super(TITULO_FRAME);
        initFrame();
    }

    private void initFrame() {
        this.setContentPane(panel1);    //IMPORTANTE PONER EL THIS
        this.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        this.setSize(new Dimension(this.getWidth()+600, this.getHeight()+450));
        this.setLocationRelativeTo(null);
        optionDialog = new OptionDialog(this);
        setAdminDialog();
        setMenu();
        setDefaultTableModels();
        setEnums();
        this.setVisible(true);
    }

    private void setMenu(){
        JMenuBar barra = new JMenuBar();
        JMenu menu = new JMenu("OPCIONES");

        itemConectar = new JMenuItem("Conectar");
        itemConectar.setActionCommand("Conectar");

        itemDesconectar = new JMenuItem("Desconectar");
        itemDesconectar.setActionCommand("Desconectar");

        itemSalir = new JMenuItem("Salir");
        itemSalir.setActionCommand("Salir");

        menu.add(itemConectar);
        menu.add(itemDesconectar);
        menu.add(itemSalir);
        barra.add(menu);
        barra.add(Box.createHorizontalGlue());
        this.setJMenuBar(barra);
    }

    private void setAdminDialog(){
        btnValidar = new JButton("Validar");
        btnValidar.setActionCommand("opciones");

        adminPassword = new JPasswordField();

        Object[] options = new Object[]{adminPassword, btnValidar};
        JOptionPane jop = new JOptionPane("Introduce la contraseña", JOptionPane.WARNING_MESSAGE, JOptionPane.YES_NO_OPTION, null, options);

        adminPasswordDialog = new JDialog(this, "Conectar", true);
        adminPasswordDialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        adminPasswordDialog.setContentPane(jop);
        adminPasswordDialog.pack();
        adminPasswordDialog.setLocationRelativeTo(this);
    }

    private void setEnums(){
        for (CategoriaArticulo categoria: CategoriaArticulo.values()) {
            categoriaCMB.addItem(categoria.getRopa());
        }
        categoriaCMB.setSelectedIndex(-1);


        for (NivelCliente nivel: NivelCliente.values()) {
            nivelClienteCMB.addItem(nivel.getNivel());
        }
        nivelClienteCMB.setSelectedIndex(-1);


        for (PaisMarca marca: PaisMarca.values()) {
            paisCMB.addItem(marca.getPais());
        }
        paisCMB.setSelectedIndex(-1);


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
