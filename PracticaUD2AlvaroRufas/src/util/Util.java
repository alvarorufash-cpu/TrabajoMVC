package util;

import javax.swing.*;

public class Util {

    public static void mensajeError(String mensaje){
        JOptionPane.showMessageDialog(null, mensaje, "ERROR", JOptionPane.ERROR_MESSAGE);
    }

    public  static void mensajeAviso(String mensaje){
        JOptionPane.showMessageDialog(null, mensaje, "AVISO", JOptionPane.WARNING_MESSAGE);
    }

    public static void mensajeInformacion(String mensaje){
        JOptionPane.showMessageDialog(null, mensaje, "Informacion", JOptionPane.INFORMATION_MESSAGE);
    }

}
