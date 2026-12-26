package gui;

import java.io.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Properties;

public class Modelo {
    private String ip;
    private String user;
    private String password;
    private String adminPassword;
    private Connection conexion;

    public Modelo(){
        getPropValues();
    }

    public String getIp(){
        return ip;
    }

    public String getUser(){
        return user;
    }

    public String getPassword(){
        return  password;
    }

    public String getAdminPassword(){
        return adminPassword;
    }

    void setPropValues(String ip, String user, String password, String adminPassword){
        try {
        Properties properties = new Properties();
        properties.setProperty("ip", ip);
        properties.setProperty("user", user);
        properties.setProperty("password", password);
        properties.setProperty("adminPassword", adminPassword);
        OutputStream out = null;

        out = new FileOutputStream("config.propierties");
        properties.store(out, null);

        } catch (FileNotFoundException e) {
            e.printStackTrace();

        } catch (IOException e) {
            e.printStackTrace();
        }

        this.ip = ip;
        this.user = user;
        this.password = password;
        this.adminPassword = adminPassword;
    }

    void getPropValues(){
        InputStream inputStream = null;
        try {

        Properties properties = new Properties();
        String propFileName = "config.propierties";
        inputStream = new FileInputStream(propFileName);

        properties.load(inputStream);
        ip = properties.getProperty("ip");
        user = properties.getProperty("user");
        password = properties.getProperty("password");
        adminPassword = properties.getProperty("adminPassword");

        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
        finally {
            if (inputStream != null){
                try {
                    inputStream.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    void conectar(){
        try {
            conexion = DriverManager.getConnection("jdbc:mysql://" + ip + ":3306/tienda_invierno", user, password);
        } catch (SQLException e) {
            try {


                conexion = DriverManager.getConnection("jdbc:mysql://" + ip + ":3306/tienda_invierno", user, password);
                PreparedStatement statement = null;

                String code = leerFichero();

                String query[] = code.split("--");

                for (String aQuery:query) {
                    statement = conexion.prepareStatement(aQuery);
                    statement.executeUpdate();
                }
                assert statement != null;
                statement.close();



            } catch (SQLException | IOException ex) {
                ex.printStackTrace();
            }
            e.printStackTrace();
        }
    }

    private String leerFichero() throws IOException {
        BufferedReader reader= new BufferedReader(new FileReader("tienda_invierno_java.sql"));
        String linea;
        StringBuilder stringBuilder = new StringBuilder();

        while ((linea = reader.readLine()) != null){
            stringBuilder.append(linea);
            stringBuilder.append(" ");
        }
        return stringBuilder.toString();
    }

    void desconectar(){
        try {
            conexion.close();
            conexion = null;
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    //INSERTAR

    //MODIFICAR

    //ELIMINAR

    //EXISTE

}
