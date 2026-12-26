package gui;

import javax.swing.*;
import java.awt.*;

public class OptionDialog extends JDialog{
    JTextField txtIP;
    JTextField txtUsuario;
    JTextField txtContrasena;
    JTextField txtContrasenaAdministrador;
    JButton btnGuardar;
    Frame owner;

    public OptionDialog(Frame owner) {
        super(owner, "Conectar", true);
        this.owner = owner;
    }

    private void initDialog(){

    }
}
