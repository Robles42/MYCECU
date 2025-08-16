/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;
import Modelo.*;

import Vista.JifHistorialRegistros;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
/**
 *
 * @author marko
 */
public class ControladorHistorial implements ActionListener{
    private Paciente paciente;
    private ConsultaClinica cc;
    private JifHistorialRegistros vista;
    private HistorialDB db = new HistorialDB();

    public ControladorHistorial(Paciente paciente, ConsultaClinica cc, JifHistorialRegistros vista) {
        this.paciente = paciente;
        this.cc = cc;
        this.vista = vista;
        
        vista.btnBuscarConsultasActivas.addActionListener(this);
        vista.btnBuscarConsultasInactivas.addActionListener(this);
        vista.btnBuscarPacientesActivos.addActionListener(this);
        vista.btnBuscarPacientesInactivos.addActionListener(this);
        vista.tblHistorialRegistros.setModel(new DefaultTableModel());
    }

    public Paciente getPaciente() {
        return paciente;
    }

    public void setPaciente(Paciente paciente) {
        this.paciente = paciente;
    }

    public ConsultaClinica getCc() {
        return cc;
    }

    public void setCc(ConsultaClinica cc) {
        this.cc = cc;
    }

    public JifHistorialRegistros getVista() {
        return vista;
    }

    public void setVista(JifHistorialRegistros vista) {
        this.vista = vista;
    }

    public HistorialDB getDb() {
        return db;
    }

    public void setDb(HistorialDB db) {
        this.db = db;
    }
    
    private void pacActivos() {
        HistorialDB hdb = new HistorialDB();
        int activarr = 0;
        if (activarr == 0) {
            vista.tblHistorialRegistros.setModel(hdb.pacActivos());
        } else {
            vista.tblHistorialRegistros.setModel(new DefaultTableModel());
    }
}   
    private void pacInactivos() {
        HistorialDB hdb = new HistorialDB();
        int activarr = 1;
        if (activarr == 1) {
            vista.tblHistorialRegistros.setModel(hdb.pacInactivos());
        } else {
            vista.tblHistorialRegistros.setModel(new DefaultTableModel());
        }
    }
    
    private void consActivas() {
        HistorialDB hdb = new HistorialDB();
        int activarr = 0;
        if (activarr == 0) {
            vista.tblHistorialRegistros.setModel(hdb.consActivas());
        } else {
            vista.tblHistorialRegistros.setModel(new DefaultTableModel());
        }
    }
    
    private void consInactivas() {
        HistorialDB hdb = new HistorialDB();
        int activarr = 1;
        if (activarr == 1) {
            vista.tblHistorialRegistros.setModel(hdb.consInactivas());
        } else {
            vista.tblHistorialRegistros.setModel(new DefaultTableModel());
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == vista.btnBuscarPacientesActivos){
            this.pacActivos();
        }
        if(e.getSource() == vista.btnBuscarPacientesInactivos){
            this.pacInactivos();
        }
        if(e.getSource() == vista.btnBuscarConsultasActivas){
            this.consActivas();
        }
        if(e.getSource() == vista.btnBuscarConsultasInactivas){
            this.consInactivas();
        }
    } 
}
