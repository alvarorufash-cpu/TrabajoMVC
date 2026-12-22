package gui;

import javax.swing.*;
import java.awt.*;

public class OptionDialog extends JDialog{
    private JTextField txtIP;
    private JTextField txtUsuario;
    private JTextField txtContrasena;
    private JTextField txtContrasenaAdministrador;
    public JButton btnGuardar;
    private Frame owner;

    public OptionDialog(Frame owner) {
        super(owner, "Conectar", true);
        this.owner = owner;
    }

    private void initDialog(){

    }
}
