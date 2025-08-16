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
public class HistorialDB extends ManejadorDB{
    public HistorialDB(){
        
    }
   
    @Override
    public int crearTabla() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public int registrar(Object obj) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public int actualizar(Object obj) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public int activar(Object obj) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public int desActivar(Object obj) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Object consultar(Object obj) {
         throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody       
    }

    @Override
    public ResultSet todos(int status) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public int contarReg(int status) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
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
    
    public DefaultTableModel pacActivos() {
        DefaultTableModel modelo = new DefaultTableModel();
        this.strConsulta = "SELECT * FROM paciente WHERE activar = 0";
        this.abrir();
        try {
            this.pstm = this.conexion.prepareStatement(this.strConsulta);
            //this.pstm.setInt(1, idPaciente);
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
            System.err.println("Surgio un error en pacActivos: " + e.getMessage());
        }
        return modelo;
    }
    
    public DefaultTableModel pacInactivos() {
        DefaultTableModel modelo = new DefaultTableModel();
        this.strConsulta = "SELECT * FROM paciente WHERE activar = 1";
        this.abrir();
        try {
            this.pstm = this.conexion.prepareStatement(this.strConsulta);
            //this.pstm.setInt(1, idPaciente);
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
            System.err.println("Surgio un error en pacInactivos: " + e.getMessage());
        }
        return modelo;
    }
    
    public DefaultTableModel consActivas() {
        DefaultTableModel modelo = new DefaultTableModel();
        this.strConsulta = "SELECT * FROM consultaClinica WHERE activar = 0";
        this.abrir();
        try {
            this.pstm = this.conexion.prepareStatement(this.strConsulta);
            //this.pstm.setInt(1, idPaciente);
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
            System.err.println("Surgio un error en consActivas: " + e.getMessage());
        }
        return modelo;
    }
    
    public DefaultTableModel consInactivas() {
        DefaultTableModel modelo = new DefaultTableModel();
        this.strConsulta = "SELECT * FROM consultaClinica WHERE activar = 1";
        this.abrir();
        try {
            this.pstm = this.conexion.prepareStatement(this.strConsulta);
            //this.pstm.setInt(1, idPaciente);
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
            System.err.println("Surgio un error en consInactivas: " + e.getMessage());
        }
        return modelo;
    }
    
}
