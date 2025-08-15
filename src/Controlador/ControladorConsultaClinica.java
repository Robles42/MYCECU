/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

import Modelo.ConsultaClinica;
import Modelo.ConsultaClinicaDB;
import Vista.JifConsultaClinica;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

import java.text.SimpleDateFormat;
import java.util.Date;

/**
 *
 * @author robles
 */
public class ControladorConsultaClinica implements ActionListener {

    private ConsultaClinica consultaClinica;
    private JifConsultaClinica vista;
    private ConsultaClinicaDB db = new ConsultaClinicaDB(); 
    
    public ControladorConsultaClinica (ConsultaClinica consultaClinica, JifConsultaClinica vista){
        this.consultaClinica = consultaClinica;
        this.vista = vista;
        
        vista.btnEliminarConsulta.addActionListener(this);
        vista.btnBuscarConsulta.addActionListener(this);
        vista.btnCancelarProceso.addActionListener(this);
        vista.btnCerrarProceso.addActionListener(this);
        vista.btnGuardarConsulta.addActionListener(this);
        vista.btnLimpiarDatos.addActionListener(this);
        vista.btnNuevaConsulta.addActionListener(this);
    }

    public ConsultaClinica getConsultaClinica() {
        return consultaClinica;
    }

    public void setConsultaClinica(ConsultaClinica consultaClinica) {
        this.consultaClinica = consultaClinica;
    }

    public JifConsultaClinica getVista() {
        return vista;
    }

    public void setVista(JifConsultaClinica vista) {
        this.vista = vista;
    }
    
    // metodos de utileria
    private void guardarDatos(){
        consultaClinica.setNumeroConsulta(vista.txtNumeroConsulta.getText());
        consultaClinica.setNombre(vista.txtNombreDoctor.getText());
        consultaClinica.setApellidoPaterno(vista.txtApellidoPaternoDoctor.getText());
        consultaClinica.setApellidoMaterno(vista.txtApellidoMaternoDoctor.getText());
        consultaClinica.setEspecialidadMedica(vista.txtEspecialidadMedica.getText());
        consultaClinica.setCedulaProfesional(vista.txtCedulaProfesional.getText());
        consultaClinica.setCorreo(vista.txtCorreoElectronico.getText());
        consultaClinica.setTelefonoContacto(vista.txtTelefonoContacto.getText());
        consultaClinica.setCurp(vista.txtCURP.getText());
        
        int idPaciente = db.obtenerIdPacientePorCurp(consultaClinica.getCurp());

        if (idPaciente != -1) {
            consultaClinica.setId_Paciente(idPaciente);
        } else {
            JOptionPane.showMessageDialog(vista, "No se encontró un paciente con esa CURP", 
                "Consulta Clinica", JOptionPane.ERROR_MESSAGE);
        }
        
        String estado = "";
        switch(vista.cmbEstado.getSelectedIndex()){
            case 0: estado = "Aguascalientes";
            break;
            case 1: estado = "Baja California";
            break;
            case 2: estado = "Baja California Sur";
            break;
            case 3: estado = "Campeche";
            break;
            case 4: estado = "Chiapas";
            break;
            case 5: estado = "Chihuahua";
            break;
            case 6: estado = "Ciudad de México";
            break;
            case 7: estado = "Coahuila";
            break;
            case 8: estado = "Colima";
            break;
            case 9: estado = "Durango";
            break;
            case 10: estado = "Guanajuato";
            break;
            case 11: estado = "Guerrero";
            break;
            case 12: estado = "Hidalgo";
            break;
            case 13: estado = "Jalisco";
            break;
            case 14: estado = "Estado de México";
            break;
            case 15: estado = "Michoacán";
            break;
            case 16: estado = "Morelos";
            break;
            case 17: estado = "Nayarit";
            break;
            case 18: estado = "Nuevo León";
            break;
            case 19: estado = "Oaxaca";
            break;
            case 20: estado = "Puebla";
            break;
            case 21: estado = "Querétaro";
            break;
            case 22: estado = "Quintana Roo";
            break;
            case 23: estado = "San Luis Potosí";
            break;
            case 24: estado = "Sinaloa";
            break;
            case 25: estado = "Sonora";
            break;
            case 26: estado = "Tabasco";
            break;
            case 27: estado = "Tamaulipas";
            break;
            case 28: estado = "Tlaxcala";
            break;
            case 29: estado = "Veracruz";
            break;
            case 30: estado = "Yucatán";
            break;
            case 31: estado = "Zacatecas";
            break;
        }
        consultaClinica.setEstado(estado);
        consultaClinica.setFechaConsulta(this.fechaConsultaMysql());
        consultaClinica.setHoraConsulta(this.horaConsultaMysql());
        consultaClinica.setDiagnosticoClinico(vista.txtDiagnosticoClinico.getText());
        consultaClinica.setMedicamentoRecetado(vista.txtMedicamentoRecetado.getText());
        consultaClinica.setInformacionAdicional(vista.txtInformacionAdicional.getText());
    }
    
    private void mostrarDatos(){
        // Asumiendo que estos métodos se utilizan para establecer los valores en la interfaz gráfica
        vista.txtNumeroConsulta.setText(consultaClinica.getNumeroConsulta());
        vista.txtNombreDoctor.setText(consultaClinica.getNombre());
        vista.txtApellidoPaternoDoctor.setText(consultaClinica.getApellidoPaterno());
        vista.txtApellidoMaternoDoctor.setText(consultaClinica.getApellidoMaterno());
        vista.txtEspecialidadMedica.setText(consultaClinica.getEspecialidadMedica());
        vista.txtCedulaProfesional.setText(consultaClinica.getCedulaProfesional());
        vista.txtCorreoElectronico.setText(consultaClinica.getCorreo());
        vista.txtTelefonoContacto.setText(consultaClinica.getTelefonoContacto());
        vista.txtCURP.setText(consultaClinica.getCurp());
        
        int index = -1;
        switch(consultaClinica.getEstado()) {
            case "Aguascalientes":
                index = 0;
                break;
            case "Baja California":
                index = 1;
                break;
            case "Baja California Sur":
                index = 2;
                break;
            case "Campeche":
                index = 3;
                break;
            case "Chiapas":
                index = 4;
                break;
            case "Chihuahua":
                index = 5;
                break;
            case "Ciudad de México":
                index = 6;
                break;
            case "Coahuila":
                index = 7;
                break;
            case "Colima":
                index = 8;
                break;
            case "Durango":
                index = 9;
                break;
            case "Guanajuato":
                index = 10;
                break;
            case "Guerrero":
                index = 11;
                break;
            case "Hidalgo":
                index = 12;
                break;
            case "Jalisco":
                index = 13;
                break;
            case "Estado de México":
                index = 14;
                break;
            case "Michoacán":
                index = 15;
                break;
            case "Morelos":
                index = 16;
                break;
            case "Nayarit":
                index = 17;
                break;
            case "Nuevo León":
                index = 18;
                break;
            case "Oaxaca":
                index = 19;
                break;
            case "Puebla":
                index = 20;
                break;
            case "Querétaro":
                index = 21;
                break;
            case "Quintana Roo":
                index = 22;
                break;
            case "San Luis Potosí":
                index = 23;
                break;
            case "Sinaloa":
                index = 24;
                break;
            case "Sonora":
                index = 25;
                break;
            case "Tabasco":
                index = 26;
                break;
            case "Tamaulipas":
                index = 27;
                break;
            case "Tlaxcala":
                index = 28;
                break;
            case "Veracruz":
                index = 29;
                break;
            case "Yucatán":
                index = 30;
                break;
            case "Zacatecas":
                index = 31;
                break;
        }
        vista.cmbEstado.setSelectedIndex(index);
        
        try{
            SimpleDateFormat formatoFecha = new SimpleDateFormat("yyyy-MM-dd");
            Date fechaConsulta = formatoFecha.parse(consultaClinica.getFechaConsulta());
            vista.jdcFechaConsulta.setDate(fechaConsulta);
        } catch (Exception e){
            JOptionPane.showMessageDialog(vista, "Surgio un error al convertir la fecha", 
                    "Consulta Clinica", JOptionPane.ERROR_MESSAGE);
        }

        try {
            SimpleDateFormat formatoHora = new SimpleDateFormat("HH:mm");
            Date horaConsulta = formatoHora.parse(consultaClinica.getHoraConsulta());

            vista.spnHoraConsulta.setValue(horaConsulta);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(vista, "Surgió un error al convertir la hora", 
                    "Consulta Clínica", JOptionPane.ERROR_MESSAGE);
        }

        vista.txtDiagnosticoClinico.setText(consultaClinica.getDiagnosticoClinico());
        vista.txtMedicamentoRecetado.setText(consultaClinica.getMedicamentoRecetado());
        vista.txtInformacionAdicional.setText(consultaClinica.getInformacionAdicional());
    }
            
            
    private String fechaConsultaMysql(){
        String fec = null;
        Date fechaSeleccionada = vista.jdcFechaConsulta.getDate();
        
        if(fechaSeleccionada != null){
            SimpleDateFormat formato = new SimpleDateFormat("yyyy/MM/dd");
            fec = formato.format(fechaSeleccionada);
        }
        else JOptionPane.showMessageDialog(vista, "Es necesario seleccionar una fecha", 
                "Consulta Clinica", JOptionPane.INFORMATION_MESSAGE);
        return fec;
    }
    
    private String horaConsultaMysql(){
        String hora = null;
        Date horaConsulta = (Date) vista.spnHoraConsulta.getValue();

        if (horaConsulta != null) {
            SimpleDateFormat formatoHora = new SimpleDateFormat("HH:mm");
            hora = formatoHora.format(horaConsulta);
        } else {
            JOptionPane.showMessageDialog(vista, "Es necesario seleccionar una hora", 
                "Consulta Clinica", JOptionPane.INFORMATION_MESSAGE);
        }
        return hora;
    }
    
    private boolean cerrarVista(){
        boolean exito = true;
        int opcion = JOptionPane.showConfirmDialog(vista, "¿Deseas cerrar la vista?",
                "ConsultaClinica", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        if (opcion == JOptionPane.YES_OPTION){
            return exito;
        }
        return !exito;
    }

    private boolean validar() {
        boolean exito = true;

        // Verificar que los campos necesarios no estén vacíos
        if (vista.txtNumeroConsulta.getText().equals("") ||
            vista.txtNombreDoctor.getText().equals("") ||
            vista.txtApellidoPaternoDoctor.getText().equals("") ||
            vista.txtApellidoMaternoDoctor.getText().equals("") ||
            vista.txtEspecialidadMedica.getText().equals("") ||
            vista.txtCedulaProfesional.getText().equals("") ||
            vista.txtCorreoElectronico.getText().equals("") ||
            vista.txtTelefonoContacto.getText().equals("") ||
            vista.txtCURP.getText().equals("") ||
            vista.jdcFechaConsulta.getDate() == null || 
            vista.txtDiagnosticoClinico.getText().equals("") ||
            vista.txtMedicamentoRecetado.getText().equals("")){
            return !exito;
        }
        return exito;
    }
    
    private void deshabilitar(){
        vista.txtNumeroConsulta.setEnabled(!true);
        vista.txtNombreDoctor.setEnabled(!true);
        vista.txtApellidoPaternoDoctor.setEnabled(!true);
        vista.txtApellidoMaternoDoctor.setEnabled(!true);
        vista.txtEspecialidadMedica.setEnabled(!true);
        vista.txtCedulaProfesional.setEnabled(!true);
        vista.txtCorreoElectronico.setEnabled(!true);
        vista.txtTelefonoContacto.setEnabled(!true);
        vista.txtCURP.setEnabled(!true);
        vista.cmbEstado.setEnabled(!true);
        vista.jdcFechaConsulta.setEnabled(!true);
        vista.spnHoraConsulta.setEnabled(!true);
        vista.txtDiagnosticoClinico.setEnabled(!true);
        vista.txtMedicamentoRecetado.setEnabled(!true);
        vista.txtInformacionAdicional.setEnabled(!true);
        vista.btnGuardarConsulta.setEnabled(!true);
        vista.btnEliminarConsulta.setEnabled(!true);
    }
    
    private void habilitar(){
        vista.txtNumeroConsulta.setEnabled(true);
        vista.txtNombreDoctor.setEnabled(true);
        vista.txtApellidoPaternoDoctor.setEnabled(true);
        vista.txtApellidoMaternoDoctor.setEnabled(true);
        vista.txtEspecialidadMedica.setEnabled(true);
        vista.txtCedulaProfesional.setEnabled(true);
        vista.txtCorreoElectronico.setEnabled(true);
        vista.txtTelefonoContacto.setEnabled(true);
        vista.txtCURP.setEnabled(true);
        vista.cmbEstado.setEnabled(true);
        vista.jdcFechaConsulta.setEnabled(true);
        vista.spnHoraConsulta.setEnabled(true);
        vista.txtDiagnosticoClinico.setEnabled(true);
        vista.txtMedicamentoRecetado.setEnabled(true);
        vista.txtInformacionAdicional.setEnabled(true);
        vista.btnGuardarConsulta.setEnabled(true);
        vista.btnEliminarConsulta.setEnabled(true);
    }
    
    private void limpiar(){
        vista.txtNumeroConsulta.setText("");
        vista.txtNombreDoctor.setText("");
        vista.txtApellidoPaternoDoctor.setText("");
        vista.txtApellidoMaternoDoctor.setText("");
        vista.txtEspecialidadMedica.setText("");
        vista.txtCedulaProfesional.setText("");
        vista.txtCorreoElectronico.setText("");
        vista.txtTelefonoContacto.setText("");
        vista.txtCURP.setText("");
        vista.cmbEstado.setSelectedIndex(0);
        vista.jdcFechaConsulta.setDate(new java.util.Date());
        vista.spnHoraConsulta.setValue(new java.util.Date());
        vista.txtDiagnosticoClinico.setText("");
        vista.txtMedicamentoRecetado.setText("");
        vista.txtInformacionAdicional.setText("");
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == vista.btnLimpiarDatos){
            this.limpiar();
        }
        
        if(e.getSource() == vista.btnCancelarProceso){
            this.limpiar();
            this.deshabilitar();
        }
        
        if(e.getSource() == vista.btnCerrarProceso){
            if(this.cerrarVista()){
                vista.dispose();
            }
        }
        
        if(e.getSource() == vista.btnNuevaConsulta){
            this.habilitar();
            vista.txtNumeroConsulta.requestFocus();
        }
        
        if(e.getSource() == vista.btnGuardarConsulta){
            ConsultaClinica conClin = null;
            if(this.validar()){
                this.guardarDatos();
                if (consultaClinica.getId_Paciente() != -1) {
                    conClin = (ConsultaClinica) db.consultar(consultaClinica);

                if(conClin == null){
                    if(db.registrar(consultaClinica)>0){
                        JOptionPane.showMessageDialog(vista, "Se registro la consulta clinica con numero de consulta: " + 
                                consultaClinica.getNumeroConsulta() + " con exito", "Consulta Clinica", JOptionPane.INFORMATION_MESSAGE);
                    } else JOptionPane.showMessageDialog(vista, "No fue posible guardarse la consulta clinica", "Consulta Clinica", JOptionPane.ERROR_MESSAGE);
                }

                else{
                    if(JOptionPane.showConfirmDialog(vista, "La consulta clinica " + vista.txtNumeroConsulta.getText() + " ya existe ¿Deseas Actualizar?", 
                            "Consulta Clinica", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE) == JOptionPane.YES_OPTION){
                            this.guardarDatos();
                            if(db.actualizar(consultaClinica)>0){
                            JOptionPane.showMessageDialog(vista, "Se actualizo la consulta clinica con numero de consulta " + consultaClinica.getNumeroConsulta()
                            + " con exito", "Consulta Clinica", JOptionPane.INFORMATION_MESSAGE);
                        } else JOptionPane.showMessageDialog(vista, "No fue posible actualizar la consulta clinica", 
                                "Consulta Clinica", JOptionPane.ERROR_MESSAGE);
                    }
                }
                this.limpiar();
                this.deshabilitar();
                }
                
            } else JOptionPane.showMessageDialog(vista, "Faltó capturar información");
        }
        
        if(e.getSource() == vista.btnBuscarConsulta){
            // validar
            if(vista.txtNumeroConsulta.getText().equals("")){
                JOptionPane.showMessageDialog(vista, "Falto capturar el numero de consulta", "Consulta Clinica", JOptionPane.ERROR_MESSAGE);
            }
            else{
                consultaClinica = new ConsultaClinica();
                consultaClinica.setNumeroConsulta(vista.txtNumeroConsulta.getText());
                consultaClinica = (ConsultaClinica) db.consultar(consultaClinica);
                
                if(consultaClinica != null){
                    this.mostrarDatos();
                    vista.btnGuardarConsulta.setEnabled(true);
                    vista.btnEliminarConsulta.setEnabled(true);
                }
                
                else JOptionPane.showMessageDialog(vista, "No se encontro el numero de consulta: " +
                        vista.txtNumeroConsulta.getText(), "Consulta Clinica", JOptionPane.ERROR_MESSAGE);
            }
        }
        
        if(e.getSource() == vista.btnEliminarConsulta){
            if(JOptionPane.showConfirmDialog(vista, "Desea deshabilitar el numero de consulta: " + consultaClinica.getNumeroConsulta(), 
                    "Consulta Clinica", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE) == JOptionPane.YES_OPTION){
                db.desActivar(consultaClinica);
                this.limpiar();
            }
        }
    }
    
    
}
