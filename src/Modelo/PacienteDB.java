/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.table.DefaultTableModel;
/**
 *
 * @author marko
 */
public class PacienteDB extends ManejadorDB{
    
    public PacienteDB(){
    }

    @Override
    public int crearTabla() {
        this.strConsulta = "create table if not exists paciente("+
                "idPaciente int auto_increment primary key, nombre varchar(100), curp char(18) unique, apellidoMaterno varchar(50), " +
                "apellidoPaterno varchar(50), genero varchar(2), fechaNac Date, " +
                "telefono varchar(20), correo varchar(40), direccion varchar(40), " +
                "estado varchar(40), fechaReg date, enfermedad varchar(500), " +
                "alergia varchar(500), grupoSanguineo varchar(5), peso float, " +
                "altura float, telefonoEmergencia varchar(20), activar int default 0)Engine = InnoDB;";
        int fila = 0;
        try{
            if(this.abrir()){
                this.pstm = this.conexion.prepareStatement(this.strConsulta);
                fila = this.pstm.executeUpdate();
                this.cerrar();
            }
        }catch(SQLException e){
            System.err.println("Surgio un error al crear la tabla " + e.getMessage());
            fila = -1;
        }
        return fila;
    }

    @Override
    public int registrar(Object obj) {
        if(!(obj instanceof Paciente)) return 0;
        
        int fila = 0;
        Paciente p = (Paciente) obj;
        
        this.strConsulta = "insert into paciente values(null,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?);";
        
        this.abrir();
        try{
            this.pstm = this.conexion.prepareStatement(this.strConsulta);
            this.pstm.setString(1, p.getNombre());
            this.pstm.setString(2, p.getCurp());
            this.pstm.setString(3, p.getApellidoMaterno());
            this.pstm.setString(4, p.getApellidoPaterno());
            this.pstm.setString(5, p.getGenero());
            this.pstm.setString(6, p.getFechaNac());
            this.pstm.setString(7, p.getTelefono());
            this.pstm.setString(8, p.getCorreo());
            this.pstm.setString(9, p.getDireccion());
            this.pstm.setString(10, p.getEstado());
            this.pstm.setString(11, p.getFechaReg());
            this.pstm.setString(12, p.getEnfermedad());
            this.pstm.setString(13, p.getAlergia());
            this.pstm.setString(14, p.getGrupoSanguineo());
            this.pstm.setFloat(15, p.getPeso());
            this.pstm.setFloat(16, p.getAltura());
            this.pstm.setString(17, p.getTelefonoEmergencia());
            this.pstm.setInt(18, 0);
            
            fila = this.pstm.executeUpdate();
             this.cerrar();
        } catch(SQLException e){
            
            fila = -1;
            System.err.println("Surgio un error al registrar" + e.getMessage());
        }
        return fila;
    }

    @Override
    public int actualizar(Object obj) {
        if (!(obj instanceof Paciente)) return 0;

    Paciente p = (Paciente) obj;
    String sql = "UPDATE paciente SET telefono = ?, correo = ?, direccion = ?, estado = ?, enfermedad = ?, alergia = ?, peso = ?, altura = ?, telefonoEmergencia = ?, nombre = ?, apellidoPaterno = ?, apellidoMaterno = ?, genero = ?, estado = ?, grupoSanguineo = ?, fechaNac = ? " +
                 "WHERE curp = ? AND activar = 0";

    int filasAfectadas = 0;

    this.abrir();
    try (PreparedStatement pstm = this.conexion.prepareStatement(sql)) {
        pstm.setString(1, p.getTelefono());
        pstm.setString(2, p.getCorreo());
        pstm.setString(3, p.getDireccion());
        pstm.setString(4, p.getEstado());
        pstm.setString(5, p.getEnfermedad());
        pstm.setString(6, p.getAlergia());
        pstm.setFloat(7, p.getPeso());
        pstm.setFloat(8, p.getAltura());
        pstm.setString(9, p.getTelefonoEmergencia());
        pstm.setString(10, p.getNombre());
        pstm.setString(11, p.getApellidoPaterno());
        pstm.setString(12, p.getApellidoMaterno());
        pstm.setString(13, p.getGenero());
        pstm.setString(14, p.getEstado());
        pstm.setString(15, p.getGrupoSanguineo());
        pstm.setString(16, p.getFechaNac());
        pstm.setString(17, p.getCurp());

        filasAfectadas = pstm.executeUpdate();

        if (filasAfectadas == 0) {
            System.out.println("No se actualizó ninguna fila: verifica que la curp esté bien escrita y tenga status=0.");
        }
    } catch (SQLException e) {
        filasAfectadas = -1;
        System.err.println("Surgió un error al actualizar el registro: " + e.getMessage());
    } finally {
        this.cerrar();
    }

    return filasAfectadas;
    }

    @Override
    public int activar(Object obj) {
        if(!(obj instanceof Paciente)) return 0;
        
        int fila =0;
        Paciente p = (Paciente) obj;
        this.strConsulta = "update paciente set activar=0 where curp =?";
        this.abrir();
            try{
                this.pstm = this.conexion.prepareStatement(this.strConsulta);
                this.pstm.setString(1,p.getCurp());
                
                
                fila = this.pstm.executeUpdate();
                this.cerrar();
            } catch(SQLException e){
                fila = -1;
                System.err.println("Surgio un error al activar el registro " + e.getMessage());
            }
            return fila;
    }

    @Override
    public int desActivar(Object obj) {
         if(!(obj instanceof Paciente)) return 0;
        
        int fila =0;
        Paciente p = (Paciente) obj;
        this.strConsulta = "update paciente set activar=1 where curp =?";
        this.abrir();
            try{
                this.pstm = this.conexion.prepareStatement(this.strConsulta);
                this.pstm.setString(1,p.getCurp());
                
                
                fila = this.pstm.executeUpdate();
                this.cerrar();
            } catch(SQLException e){
                fila = -1;
                System.err.println("Surgio un error al desactivar el registrar " + e.getMessage());
            }
            return fila;
    }

    @Override
    public Object consultar(Object obj) {
        if(!(obj instanceof Paciente)) return 0;
        
        Paciente p = (Paciente) obj;
        this.strConsulta = "SELECT * FROM paciente WHERE activar = 0 and curp = ?";
        this.abrir();
        try{
            this.pstm = this.conexion.prepareStatement(this.strConsulta);
            this.pstm.setString(1, p.getCurp());
            registros = this.pstm.executeQuery();
            if(registros.next()){
                
                p.setNombre(registros.getString("nombre"));
                p.setApellidoMaterno(registros.getString("apellidoMaterno"));
                p.setApellidoPaterno(registros.getString("apellidoPaterno"));
                p.setTelefono(registros.getString("telefono"));
                p.setDireccion(registros.getString("direccion"));
                p.setCurp(registros.getString("curp"));
                p.setGenero(registros.getString("genero"));
                p.setFechaNac(registros.getString("fechaNac"));
                p.setCorreo(registros.getString("correo"));
                p.setEstado(registros.getString("estado"));
                p.setFechaReg(registros.getString("fechaReg"));
                p.setEnfermedad(registros.getString("enfermedad"));
                p.setAlergia(registros.getString("alergia"));
                p.setGrupoSanguineo(registros.getString("grupoSanguineo"));
                p.setPeso(registros.getFloat("peso"));
                p.setAltura(registros.getFloat("altura"));
                p.setTelefonoEmergencia(registros.getString("telefonoEmergencia"));
                
            } else p = null;
            this.cerrar();
        } catch(SQLException e){
            
            System.err.println("Surgio un error al consultar el registro " + e.getMessage());
        }
        return p;
    }

    @Override
    public ResultSet todos(int status) {
        this.strConsulta = "select * from paciente where activar = ?";
        this.abrir();
        try{
            this.pstm = this.conexion.prepareStatement(this.strConsulta);
            this.pstm.setInt(1, status);
            
            
            registros = this.pstm.executeQuery();
            
        } catch(SQLException e){
            
            System.err.println("Surgio un error al mostrar todos " + e.getMessage());
        }
        return registros;
    }

    @Override
    public int contarReg(int status) {
        int cantidad = 0;
        
        this.strConsulta = "select count(*) as cantidad from paciente where activar = ?";
        this.abrir();
        try{
            this.pstm = this.conexion.prepareStatement(this.strConsulta);
            this.pstm.setInt(1, status);
            
            
            registros = this.pstm.executeQuery();
            if(registros.next()) cantidad = registros.getInt("cantidad");
            
        } catch(SQLException e){
            
            System.err.println("Surgio un error al contar " + e.getMessage());
        }
        return cantidad;
    }
    
    public DefaultTableModel mostrarTabla(){
        DefaultTableModel modelo = new DefaultTableModel();
        
        PacienteDB db = new PacienteDB();
        ResultSet reg = db.todos(0);
        
        try{
            // obtener los campos de la tabla
            ResultSetMetaData metaData = reg.getMetaData();
            int columnas = metaData.getColumnCount();
            
            // agregar columnas
            for(int i = 1; i <= columnas; i++){
                modelo.addColumn(metaData.getColumnLabel(i));
            }
            
            while (reg.next()){
                Object[] fila = new Object[columnas];
                for(int i = 1; i <= columnas; i++){
                    fila[i - 1] = reg.getObject(i);
                }
                modelo.addRow(fila); // agregar los registros
            }
            
        }catch(SQLException e){
            
            System.err.println("Surgio un error " + e.getMessage());
        }
        return modelo;
        
    }
}
