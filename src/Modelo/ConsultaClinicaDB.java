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
public class ConsultaClinicaDB extends ManejadorDB{
    
    public ConsultaClinicaDB(){
        
    }
    
    public int obtenerIdPacientePorCurp(String curp) {
        int idPaciente = -1;
        this.strConsulta = "SELECT idPaciente FROM paciente WHERE curp = ?";

        this.abrir();
        try {
            this.pstm = this.conexion.prepareStatement(this.strConsulta);
            this.pstm.setString(1, curp);
            ResultSet rs = this.pstm.executeQuery();
            if (rs.next()) {
                idPaciente = rs.getInt("idPaciente");
            }
            this.cerrar();
        } catch (SQLException e) {
            System.err.println("Surgió un error al obtener el idPaciente por CURP: " + e.getMessage());
        }

        return idPaciente;
    }
    
    @Override
    public int crearTabla() {
        this.strConsulta = "create table if not exists consultaClinica ("+
                "id int auto_increment primary key, numeroConsulta varchar(20), nombre varchar(100), " +
                "apellidoMaterno varchar(50), apellidoPaterno varchar(50), especialidadMedica varchar(100), " +
                "cedulaProfesional varchar(50), correo varchar(40), telefonoContacto varchar(20), curp varchar(18), " +
                "estado varchar(40), fechaConsulta DATE, horaConsulta TIME, diagnosticoClinico varchar(1000), " +
                "medicamentoRecetado varchar(1000), informacionAdicional varchar(1000) null, activar int default 0, " +
                "id_paciente int, foreign key (id_paciente) references paciente(idPaciente) on delete cascade "+
                "on update cascade) Engine = InnoDB;";
        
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
        if(!(obj instanceof ConsultaClinica)) return 0;
        
        int fila = 0;
        ConsultaClinica p = (ConsultaClinica) obj;
        this.strConsulta = "INSERT INTO consultaClinica (" +
    "numeroConsulta, nombre, apellidoMaterno, apellidoPaterno, especialidadMedica, " +
    "cedulaProfesional, correo, telefonoContacto, curp, estado, fechaConsulta, horaConsulta, " +
    "diagnosticoClinico, medicamentoRecetado, informacionAdicional, id_paciente, activar" +
") VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        
        this.abrir();
        try{
            this.pstm = this.conexion.prepareStatement(this.strConsulta);
            this.pstm.setString(1, p.getNumeroConsulta());
            this.pstm.setString(2, p.getNombre());
            this.pstm.setString(3, p.getApellidoMaterno());
            this.pstm.setString(4, p.getApellidoPaterno());
            this.pstm.setString(5, p.getEspecialidadMedica());
            this.pstm.setString(6, p.getCedulaProfesional());
            this.pstm.setString(7, p.getCorreo());
            this.pstm.setString(8, p.getTelefonoContacto());
            this.pstm.setString(9, p.getCurp());
            this.pstm.setString(10, p.getEstado());
            this.pstm.setString(11, p.getFechaConsulta());
            this.pstm.setString(12, p.getHoraConsulta());
            this.pstm.setString(13, p.getDiagnosticoClinico());
            this.pstm.setString(14, p.getMedicamentoRecetado());
            this.pstm.setString(15, p.getInformacionAdicional());
            this.pstm.setInt(16, p.getId_Paciente());
            this.pstm.setInt(17, 0);
            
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
        if (!(obj instanceof ConsultaClinica)) return 0;

    ConsultaClinica p = (ConsultaClinica) obj;
    String sql = "UPDATE consultaClinica SET "
            + "nombre = ?, apellidoPaterno = ?, apellidoMaterno = ?, "
            + "especialidadMedica = ?, cedulaProfesional = ?, correo = ?, "
            + "telefonoContacto = ?, curp = ?, estado = ?, fechaConsulta = ?, "
            + "horaConsulta = ?, diagnosticoClinico = ?, medicamentoRecetado = ?, "
            + "informacionAdicional = ?" +
                 "WHERE numeroConsulta = ? AND activar = 0";

    int filasAfectadas = 0;

    this.abrir();
    try (PreparedStatement pstm = this.conexion.prepareStatement(sql)) {
        pstm.setString(1, p.getNombre());
        pstm.setString(2, p.getApellidoPaterno());
        pstm.setString(3, p.getApellidoMaterno());
        pstm.setString(4, p.getEspecialidadMedica());
        pstm.setString(5, p.getCedulaProfesional());
        pstm.setString(6, p.getCorreo()); 
        pstm.setString(7, p.getTelefonoContacto());
        pstm.setString(8, p.getCurp());
        pstm.setString(9, p.getEstado());
        pstm.setString(10, p.getFechaConsulta());
        pstm.setString(11, p.getHoraConsulta());
        pstm.setString(12, p.getDiagnosticoClinico());
        pstm.setString(13, p.getMedicamentoRecetado());
        pstm.setString(14, p.getInformacionAdicional());
        pstm.setString(15, p.getNumeroConsulta());
        
        filasAfectadas = pstm.executeUpdate();

        if (filasAfectadas == 0) {
            System.out.println("No se actualizó ninguna fila: verifica que el numero de consulta exista y tenga status=0.");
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
        if(!(obj instanceof ConsultaClinica)) return 0;
        
        int fila =0;
        ConsultaClinica p = (ConsultaClinica) obj;
        this.strConsulta = "update consultaClinica set activar=0 where numeroConsulta =?";
        this.abrir();
            try{
                this.pstm = this.conexion.prepareStatement(this.strConsulta);
                this.pstm.setString(1,p.getNumeroConsulta());
                
                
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
         if(!(obj instanceof ConsultaClinica)) return 0;
        
        int fila =0;
        ConsultaClinica p = (ConsultaClinica) obj;
        this.strConsulta = "update consultaClinica set activar=1 where numeroConsulta =?";
        this.abrir();
            try{
                this.pstm = this.conexion.prepareStatement(this.strConsulta);
                this.pstm.setString(1,p.getNumeroConsulta());
                
                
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
        if (!(obj instanceof ConsultaClinica)) return 0;

        ConsultaClinica c = (ConsultaClinica) obj;
        Paciente p = new Paciente();

        this.strConsulta = "SELECT cc.*, p.curp " +
            "FROM consultaClinica cc " +
            "JOIN paciente p ON cc.id_paciente = p.idPaciente " +
            "WHERE cc.activar = 0 AND cc.numeroConsulta = ?";

        this.abrir();
        try {
            this.pstm = this.conexion.prepareStatement(this.strConsulta);
            this.pstm.setString(1, c.getNumeroConsulta());
            registros = this.pstm.executeQuery();
            if (registros.next()) {
                c.setNombre(registros.getString("nombre"));
                c.setApellidoPaterno(registros.getString("apellidoPaterno"));
                c.setApellidoMaterno(registros.getString("apellidoMaterno"));
                c.setEspecialidadMedica(registros.getString("especialidadMedica"));
                c.setCedulaProfesional(registros.getString("cedulaProfesional"));
                c.setCorreo(registros.getString("correo"));
                c.setTelefonoContacto(registros.getString("telefonoContacto"));
                c.setCurp(registros.getString("curp"));
                c.setEstado(registros.getString("estado"));
                c.setFechaConsulta(registros.getString("fechaConsulta"));
                c.setHoraConsulta(registros.getString("horaConsulta"));
                c.setDiagnosticoClinico(registros.getString("diagnosticoClinico"));
                c.setMedicamentoRecetado(registros.getString("medicamentoRecetado"));
                c.setInformacionAdicional(registros.getString("informacionAdicional"));

                p.setCurp(registros.getString("curp"));
            } else {
                c = null;
            }
            this.cerrar();
        } catch (SQLException e) {
            System.err.println("Surgió un error al consultar el registro " + e.getMessage());
        }
        return c;
    }

    @Override
    public ResultSet todos(int status) {
        this.strConsulta = "select * from consultaClinica where activar = ?";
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
        
        this.strConsulta = "select count(*) as cantidad from consultaClinica where activar = ?";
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
        
        ConsultaClinicaDB db = new ConsultaClinicaDB();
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
                modelo.addRow(fila);
            }
            
        }catch(SQLException e){
            
            System.err.println("Surgio un error " + e.getMessage());
        }
        return modelo;
        
    }
    
    public DefaultTableModel mostrarPorPaciente(int idPaciente) {
        DefaultTableModel modelo = new DefaultTableModel();
        this.strConsulta = "SELECT * FROM consultaClinica WHERE activar = 0 AND id_paciente = ?";
        this.abrir();
        try {
            this.pstm = this.conexion.prepareStatement(this.strConsulta);
            this.pstm.setInt(1, idPaciente);
            ResultSet reg = this.pstm.executeQuery();

            ResultSetMetaData metaData = reg.getMetaData();
            int columnas = metaData.getColumnCount();

            // agregar columnas
            for (int i = 1; i <= columnas; i++) {
                modelo.addColumn(metaData.getColumnLabel(i));
            }

            // agregar filas
            while (reg.next()) {
                Object[] fila = new Object[columnas];
                for (int i = 1; i <= columnas; i++) {
                    fila[i - 1] = reg.getObject(i);
                }
                modelo.addRow(fila);
            }
            this.cerrar();
        } catch (SQLException e) {
            System.err.println("Surgio un error en mostrarPorPaciente: " + e.getMessage());
        }
        return modelo;
    }

}