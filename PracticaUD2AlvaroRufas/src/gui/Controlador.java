package gui;

import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;

public class Controlador implements ActionListener, ListSelectionListener, WindowListener {

    private Modelo modelo;
    private Vista vista;
    boolean refrescar;

    public Controlador(Modelo modelo, Vista vista) {
        this.modelo = modelo;
        this.vista = vista;
        modelo.conectar();
        addActionListener(this);
        addWindowSelectionListener(this);
        setOption();
    }

    private void addActionListener(ActionListener listener){
        vista.btnAnadirArticulo.addActionListener(listener);
        vista.btnModificarArticulo.addActionListener(listener);
        vista.btnEliminarArticulo.addActionListener(listener);

        vista.btnAnadirCliente.addActionListener(listener);
        vista.btnModificarCliente.addActionListener(listener);
        vista.btnEliminarCliente.addActionListener(listener);

        vista.btnAnadirMarca.addActionListener(listener);
        vista.btnModificarMarca.addActionListener(listener);
        vista.btnEliminarMarca.addActionListener(listener);

        vista.optionDialog.btnGuardar.addActionListener(listener);

        vista.itemConectar.addActionListener(listener);
        vista.itemDesconectar.addActionListener(listener);
        vista.itemSalir.addActionListener(listener);

        vista.btnValidar.addActionListener(listener);
    }

    private void addWindowSelectionListener(WindowListener listener){
        vista.addWindowListener(listener);
    }

    private void setOption(){
        vista.optionDialog.txtIP.setText(modelo.getIp());
        vista.optionDialog.txtUsuario.setText(modelo.getUser());
        vista.optionDialog.txtContrasena.setText(modelo.getPassword());
        vista.optionDialog.txtContrasenaAdministrador.setText(modelo.getAdminPassword());
    }

    @Override
    public void actionPerformed(ActionEvent e) {

    }

    @Override
    public void windowOpened(WindowEvent e) {

    }

    @Override
    public void windowClosing(WindowEvent e) {

    }

    @Override
    public void windowClosed(WindowEvent e) {

    }

    @Override
    public void windowIconified(WindowEvent e) {

    }

    @Override
    public void windowDeiconified(WindowEvent e) {

    }

    @Override
    public void windowActivated(WindowEvent e) {

    }

    @Override
    public void windowDeactivated(WindowEvent e) {

    }

    @Override
    public void valueChanged(ListSelectionEvent e) {

    }
}
