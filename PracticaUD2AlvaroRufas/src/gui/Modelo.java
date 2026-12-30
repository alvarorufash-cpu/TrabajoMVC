package gui;

import java.io.*;
import java.sql.*;
import java.time.LocalDate;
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
    void insertarArticulo(String nombre, String codigo, String marca, String categoria, String cliente,  float precio, LocalDate fechaAlta){
        String sentenciaSQL = "INSERT INTO articulos(nombre, codigo, idmarca, categoria, idcliente, precio, fechaalta)" +
                "VALUES(?,?,?,?,?,?,?)";
        PreparedStatement sentencia = null;

        int idMarca = Integer.valueOf(marca.split("")[0]);
        int idCliente = Integer.valueOf(cliente.split("")[0]);

        try {
            sentencia = conexion.prepareStatement(sentenciaSQL);
            sentencia.setString(1, nombre);
            sentencia.setString(2, codigo);
            sentencia.setInt(3, idMarca);
            sentencia.setString(4, categoria);
            sentencia.setInt(5, idCliente);
            sentencia.setFloat(6, precio);
            sentencia.setDate(7, Date.valueOf(fechaAlta));
            sentencia.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            if (sentencia != null){
                try {
                    sentencia.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }

    }

    void insertarMarca(String nombre, String pais, int anoFundacion, String web, String contacto){
        String sentenciaSQL = "INSERT INTO marcas(nombre, pais, anofundacion, web, contacto)" +
                "VALUES (?,?,?,?,?)";

        PreparedStatement sentencia = null;

        try {
            sentencia = conexion.prepareStatement(sentenciaSQL);
            sentencia.setString(1, nombre);
            sentencia.setString(2, pais);
            sentencia.setInt(3, anoFundacion);
            sentencia.setString(4, web);
            sentencia.setString(5, contacto);
            sentencia.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            if (sentencia != null){
                try {
                    sentencia.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }

    }

    void insertarCliente(String nombre, String apellidos, String dni, LocalDate fechaNacimiento, String nivel){
        String sentenciaSQL = "INSERT INTO clientes(nombre, apellidos, dni, fechanacimiento, nivel)" +
                "VALUES(?,?,?,?,?)";

        PreparedStatement sentencia = null;

        try {
            sentencia = conexion.prepareStatement(sentenciaSQL);
            sentencia.setString(1, nombre);
            sentencia.setString(2, apellidos);
            sentencia.setString(3, dni);
            sentencia.setDate(4, Date.valueOf(fechaNacimiento));
            sentencia.setString(5, nivel);
            sentencia.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            if (sentencia != null){
                try {
                    sentencia.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    //MODIFICAR
    void modificarArticulo(String nombre, String codigo, String marca, String categoria, String cliente,  float precio, LocalDate fechaAlta, int idarticulo){
        String sentenciaSQL = "UPDATE articulos SET nombre = ?, codigo = ?, idmarca = ?," +
                " categoria = ?, idcliente = ?, precio = ?, fechaalta = ? WHERE idarticulo = ?";

        PreparedStatement sentencia = null;

        int idMarca = Integer.valueOf(marca.split("")[0]);
        int idCliente = Integer.valueOf(cliente.split("")[0]);

        try {
            sentencia = conexion.prepareStatement(sentenciaSQL);
            sentencia.setString(1, nombre);
            sentencia.setString(2, codigo);
            sentencia.setInt(3, idMarca);
            sentencia.setString(4, categoria);
            sentencia.setInt(5, idCliente);
            sentencia.setFloat(6, precio);
            sentencia.setDate(7, Date.valueOf(fechaAlta));
            sentencia.setInt(8, idarticulo);
            sentencia.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            if (sentencia != null){
                try {
                    sentencia.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }

    }

    void modificarMarca(String nombre, String pais, int anoFundacion, String web, String contacto, int idmarca){
        String sentenciaSQL = "UPDATE marcas SET nombre = ?, pais = ?, anofundacion = ?, web = ?, contacto = ? WHERE idmarca = ?";

        PreparedStatement sentencia = null;

        try {
            sentencia = conexion.prepareStatement(sentenciaSQL);
            sentencia.setString(1, nombre);
            sentencia.setString(2, pais);
            sentencia.setInt(3, anoFundacion);
            sentencia.setString(4, web);
            sentencia.setString(5, contacto);
            sentencia.setInt(6, idmarca);
            sentencia.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            if (sentencia != null){
                try {
                    sentencia.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }

    }

    void modificarCliente(String nombre, String apellidos, String dni, LocalDate fechaNacimiento, String nivel, int idcliente){
        String sentenciaSQL = "UPDATE clientes SET nombre = ?, apellidos = ?, dni = ?, fechanacimiento = ?, nivel = ? WHERE idcliente = ?";

        PreparedStatement sentencia = null;

        try {
            sentencia = conexion.prepareStatement(sentenciaSQL);
            sentencia.setString(1, nombre);
            sentencia.setString(2, apellidos);
            sentencia.setString(3, dni);
            sentencia.setDate(4, Date.valueOf(fechaNacimiento));
            sentencia.setString(5, nivel);
            sentencia.setInt(6, idcliente);
            sentencia.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            if (sentencia != null){
                try {
                    sentencia.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    //ELIMINAR
    void eliminarArticulo(int idArticulos){
        String sentenciaSQL = "DELETE FROM articulos WHERE idArticulos = ?";

        PreparedStatement sentencia = null;

        try {
            sentencia = conexion.prepareStatement(sentenciaSQL);
            sentencia.setInt(1, idArticulos);
            sentencia.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }finally {
            if (sentencia != null){
                try {
                    sentencia.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    void eliminarMarca(int idMarca){
        String sentenciaSQL = "DELETE FROM marcas WHERE idMarca = ?";

        PreparedStatement sentencia = null;

        try {
            sentencia = conexion.prepareStatement(sentenciaSQL);
            sentencia.setInt(1, idMarca);
            sentencia.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            if (sentencia != null){
                try {
                    sentencia.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    void eliminarCliente(int idCliente){
        String sentenciaSQL = "DELETE FROM clientes WHERE idCliente = ?";

        PreparedStatement sentencia = null;

        try {
            sentencia = conexion.prepareStatement(sentenciaSQL);
            sentencia.setInt(1, idCliente);
            sentencia.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            if (sentencia != null){
                try {
                    sentencia.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    //CONSULTAR
    ResultSet consultarArticulo() throws SQLException {
        String sentenciaSQL = "SELECT idarticulo as 'ID', " +
                "nombre as 'Nombre', codigo as 'Codigo', "+
                "concat (m.idmarca, ' - ', m.nombre) as 'Marca'," +
                "categoria as 'Categoria', " +
                "concat (c.idcliente, ' - ', c.nombre, ' ', c.apellidos) as 'Cliente', " +
                "precio as 'Precio', fechaalta as 'Fecha de alta' FROM articulos as a" +
                "inner join marcas as m " +
                "on m.idmarca = a.idmarca" +
                "inner join clientes as c " +
                "on c.idcliente = a.idcliente";

        PreparedStatement sentencia = null;
        ResultSet resultado = null;

        sentencia = conexion.prepareStatement(sentenciaSQL);
        resultado = sentencia.executeQuery();

        return resultado;
    }

    ResultSet consultarMarca() throws SQLException {
        String sentenciaSQL = "SELECT idmarca as 'ID', " +
                "nombre as 'Nombre', pais as 'Pais', anofundacion as 'Año de fundacion', " +
                "web as 'Pagina web de la marca', contacto as 'Contacto' FROM marcas";

        PreparedStatement sentencia = null;
        ResultSet resultado = null;

        sentencia = conexion.prepareStatement(sentenciaSQL);
        resultado = sentencia.executeQuery();

        return resultado;
    }

    ResultSet consultarCliente() throws SQLException {
        String sentenciaSQL = "SELECT idcliente as 'ID', nombre as 'Nombre', apellidos as 'Apellidos' " +
                "dni as 'DNI', fechanacimiento as 'Fecha de nacimiento', nivel as 'Nivel' FROM clientes";

        PreparedStatement sentencia = null;
        ResultSet resultado = null;

        sentencia = conexion.prepareStatement(sentenciaSQL);
        resultado = sentencia.executeQuery();

        return resultado;
    }

    //EXISTE
    public boolean existeCodigoArticulo(String codigo){
        String consulta = "SELECT existeCodigoArticulo(?)";
        PreparedStatement function;
        boolean CodigoExiste = false;

        try {
            function = conexion.prepareStatement(consulta);
            function.setString(1, codigo);
            ResultSet rs = function.executeQuery();
            rs.next();
            CodigoExiste = rs.getBoolean(1);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return CodigoExiste;
    }

    public boolean existeNombreMarca(String nombre){
        String consulta = "SELECT existeNombreMarca(?)";
        PreparedStatement function;
        boolean NombreMarcaExiste = false;

        try {
            function = conexion.prepareStatement(consulta);
            function.setString(1, nombre);
            ResultSet rs = function.executeQuery();
            rs.next();
            NombreMarcaExiste = rs.getBoolean(1);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return NombreMarcaExiste;

    }

    public boolean existeDniCliente(String dni){
        String consulta = "SELECT existeDniCliente(?)";
        PreparedStatement function;
        boolean dniClienteExiste = false;

        try {
            function = conexion.prepareStatement(consulta);
            function.setString(1, dni);
            ResultSet rs = function.executeQuery();
            rs.next();
            dniClienteExiste = rs.getBoolean(1);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return dniClienteExiste;
    }
}
