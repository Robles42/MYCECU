/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;
import Modelo.Paciente;
import Modelo.ConsultaClinicaDB;

import Vista.JifPaciente;
import Modelo.PacienteDB;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 *
 * @author robles
 */
public class ControladorPaciente implements ActionListener {
    private Paciente paciente;
    private JifPaciente vista;
    private PacienteDB db = new PacienteDB();
    
    


    public ControladorPaciente(Paciente paciente, JifPaciente vista) {
        this.paciente = paciente;
        this.vista = vista;
        
        vista.btnBuscarPaciente.addActionListener(this);
        vista.btnCancelarProceso.addActionListener(this);
        vista.btnCerrarProceso.addActionListener(this);
        vista.btnEliminarPaciente.addActionListener(this);
        vista.btnGuardarPaciente.addActionListener(this);
        vista.btnLimpiarDatos.addActionListener(this);
        vista.btnNuevoPaciente.addActionListener(this);
        vista.cmbEstado.addActionListener(this);
        vista.cmbGrupoSanguineo.addActionListener(this);
        vista.rdbFemenino.addActionListener(this);
        vista.rdbMasculino.addActionListener(this);
        vista.rdbNoAlergia.addActionListener(this);
        vista.rdbNoEnfermedad.addActionListener(this);
        vista.rdbSiAlergia.addActionListener(this);
        vista.rdbSiEnfermedad.addActionListener(this);
        vista.tblConsultasMedicas.setModel(new DefaultTableModel());
        vista.txtAlergia.addActionListener(this);
        vista.txtAltura.addActionListener(this);
        vista.txtApellidoMaterno.addActionListener(this);
        vista.txtApellidoPaterno.addActionListener(this);
        vista.txtCURP.addActionListener(this);
        vista.txtCorreoElectronico.addActionListener(this);
        vista.txtDireccion.addActionListener(this);
        vista.txtEnfermedadCronica.addActionListener(this);
        vista.txtNombre.addActionListener(this);
        vista.txtPeso.addActionListener(this);
        vista.txtTelefono.addActionListener(this);
        vista.txtTelefonoEmergencia.addActionListener(this);
    }

    public Paciente getPaciente() {
        return paciente;
    }

    public void setPaciente(Paciente paciente) {
        this.paciente = paciente;
    }

    public JifPaciente getVista() {
        return vista;
    }

    public void setVista(JifPaciente vista) {
        this.vista = vista;
    }
    
    private void guardarDatos(){
        paciente.setNombre(vista.txtNombre.getText());
        paciente.setCurp(vista.txtCURP.getText());
        paciente.setApellidoPaterno(vista.txtApellidoPaterno.getText());
        paciente.setApellidoMaterno(vista.txtApellidoMaterno.getText());
        if(vista.rdbMasculino.isSelected()){
            paciente.setGenero("H");
        }else {
            paciente.setGenero("M");
        }
        paciente.setTelefono(vista.txtTelefono.getText());
        paciente.setCorreo(vista.txtCorreoElectronico.getText());
        paciente.setDireccion(vista.txtDireccion.getText());
        
        String estadoo = "";
        switch (vista.cmbEstado.getSelectedIndex()) {
    case 0: estadoo = "Aguascalientes"; break;
    case 1: estadoo = "Baja California"; break;
    case 2: estadoo = "Baja California Sur"; break;
    case 3: estadoo = "Campeche"; break;
    case 4: estadoo = "Chiapas"; break;
    case 5: estadoo = "Chihuahua"; break;
    case 6: estadoo = "Ciudad de México"; break;
    case 7: estadoo = "Coahuila"; break;
    case 8: estadoo = "Colima"; break;
    case 9: estadoo = "Durango"; break;
    case 10: estadoo = "Guanajuato"; break;
    case 11: estadoo = "Guerrero"; break;
    case 12: estadoo = "Hidalgo"; break;
    case 13: estadoo = "Jalisco"; break;
    case 14: estadoo = "Estado de México"; break;
    case 15: estadoo = "Michoacán"; break;
    case 16: estadoo = "Morelos"; break;
    case 17: estadoo = "Nayarit"; break;
    case 18: estadoo = "Nuevo León"; break;
    case 19: estadoo = "Oaxaca"; break;
    case 20: estadoo = "Puebla"; break;
    case 21: estadoo = "Querétaro"; break;
    case 22: estadoo = "Quintana Roo"; break;
    case 23: estadoo = "San Luis Potosí"; break;
    case 24: estadoo = "Sinaloa"; break;
    case 25: estadoo = "Sonora"; break;
    case 26: estadoo = "Tabasco"; break;
    case 27: estadoo = "Tamaulipas"; break;
    case 28: estadoo = "Tlaxcala"; break;
    case 29: estadoo = "Veracruz"; break;
    case 30: estadoo = "Yucatán"; break;
    case 31: estadoo = "Zacatecas"; break;
    default: estadoo = ""; break;
    }   

        paciente.setEstado(estadoo);
        
        if(vista.rdbSiAlergia.isSelected()){
            vista.txtAlergia.setEnabled(true);
            paciente.setAlergia(vista.txtAlergia.getText());
        }else{
            vista.txtAlergia.setEnabled(false);
        }
        if(vista.rdbSiEnfermedad.isSelected()){
            vista.txtEnfermedadCronica.setEnabled(true);
            paciente.setEnfermedad(vista.txtEnfermedadCronica.getText());
        }else{
            vista.txtEnfermedadCronica.setEnabled(false);
        }
        String sangre = "";
        switch(vista.cmbGrupoSanguineo.getSelectedIndex()){
            case 0: sangre = "A+"; break;
            case 1: sangre = "A-"; break;
            case 2: sangre = "B+"; break;
            case 3: sangre = "B-"; break;
            case 4: sangre = "AB+"; break;
            case 5: sangre = "AB-"; break;
            case 6: sangre = "O+"; break;
            case 7: sangre = "O-"; break;
        }
        paciente.setGrupoSanguineo(sangre);
        paciente.setPeso(Float.parseFloat(vista.txtPeso.getText()));
        paciente.setAltura(Float.parseFloat(vista.txtAltura.getText()));
        paciente.setTelefonoEmergencia(vista.txtTelefonoEmergencia.getText());
        paciente.setFechaNac(this.fechaMysql());
        paciente.setFechaReg(this.fechaMysqll());
        
    }
    
    private void mostrarDatos(){
        vista.txtNombre.setText(paciente.getNombre());
        vista.txtCURP.setText(paciente.getCurp());
        vista.txtApellidoPaterno.setText(paciente.getApellidoPaterno());
        vista.txtApellidoMaterno.setText(paciente.getApellidoMaterno());
        if(paciente.getGenero().equals("H")){
            vista.rdbMasculino.setSelected(true);
        }
        else{
        vista.rdbFemenino.setSelected(true);
        }
        vista.txtTelefono.setText(paciente.getTelefono());
        vista.txtCorreoElectronico.setText(paciente.getCorreo());
        vista.txtDireccion.setText(paciente.getDireccion());
        int index = -1;
        switch (paciente.getEstado()) { 
    case "Aguascalientes": index = 0; break;
    case "Baja California": index = 1; break;
    case "Baja California Sur": index = 2; break;
    case "Campeche": index = 3; break;
    case "Chiapas": index = 4; break;
    case "Chihuahua": index = 5; break;
    case "Ciudad de México": index = 6; break;
    case "Coahuila": index = 7; break;
    case "Colima": index = 8; break;
    case "Durango": index = 9; break;
    case "Guanajuato": index = 10; break;
    case "Guerrero": index = 11; break;
    case "Hidalgo": index = 12; break;
    case "Jalisco": index = 13; break;
    case "Estado de México": index = 14; break;
    case "Michoacán": index = 15; break;
    case "Morelos": index = 16; break;
    case "Nayarit": index = 17; break;
    case "Nuevo León": index = 18; break;
    case "Oaxaca": index = 19; break;
    case "Puebla": index = 20; break;
    case "Querétaro": index = 21; break;
    case "Quintana Roo": index = 22; break;
    case "San Luis Potosí": index = 23; break;
    case "Sinaloa": index = 24; break;
    case "Sonora": index = 25; break;
    case "Tabasco": index = 26; break;
    case "Tamaulipas": index = 27; break;
    case "Tlaxcala": index = 28; break;
    case "Veracruz": index = 29; break;
    case "Yucatán": index = 30; break;
    case "Zacatecas": index = 31; break;
    default: index = -1; break;
}
        vista.cmbEstado.setSelectedIndex(index);
        if(paciente.getAlergia()!=null){
            vista.rdbSiAlergia.setSelected(true);
            vista.txtAlergia.setText(paciente.getAlergia());
        }else{
            vista.rdbNoAlergia.setSelected(true);
        }
        if(paciente.getEnfermedad()!=null){
            vista.rdbSiEnfermedad.setSelected(true);
            vista.txtEnfermedadCronica.setText(paciente.getEnfermedad());
        }else{
            vista.rdbNoEnfermedad.setSelected(true);
        }
        
        int indeex = -1;
        switch(paciente.getGrupoSanguineo()){
            case "A+": indeex = 0; break;
            case "A-": indeex = 1; break;
            case "B+": indeex = 2; break;
            case "B-": indeex = 3; break;
            case "AB+": indeex = 4; break;
            case "AB-": indeex = 5; break;
            case "O+": indeex = 6; break;
            case "O-": indeex = 7; break;
        }
        vista.cmbGrupoSanguineo.setSelectedIndex(indeex);
        vista.txtPeso.setText(String.valueOf(paciente.getPeso()));
        vista.txtAltura.setText(String.valueOf(paciente.getAltura()));
        vista.txtTelefonoEmergencia.setText(paciente.getTelefonoEmergencia());
        
        try{
            SimpleDateFormat formato = new SimpleDateFormat("yyy-MM-dd");
            Date fecha = formato.parse(paciente.getFechaNac());
            vista.jdcFechaNacimiento.setDate(fecha); 
        }catch(Exception e){
            JOptionPane.showMessageDialog(vista, 
                    "Surgio un error al convertir fecha",
                    "Paciente ",JOptionPane.ERROR_MESSAGE);
        }
        
        try{
            SimpleDateFormat formato = new SimpleDateFormat("yyy-MM-dd");
            Date fecha = formato.parse(paciente.getFechaReg());
            vista.jdcFechaRegistro.setDate(fecha); 
        }catch(Exception e){
            JOptionPane.showMessageDialog(vista, 
                    "Surgio un error al convertir fecha",
                    "Paciente1 ",JOptionPane.ERROR_MESSAGE);
        }
        cargarConsultasPacientePorCurp(paciente.getCurp());
    }
    
    private void cargarConsultasPacientePorCurp(String curp) {
        ConsultaClinicaDB ccdb = new ConsultaClinicaDB();
        int idPaciente = ccdb.obtenerIdPacientePorCurp(curp);
        if (idPaciente != -1) {
            vista.tblConsultasMedicas.setModel(ccdb.mostrarPorPaciente(idPaciente));
        } else {
            vista.tblConsultasMedicas.setModel(new DefaultTableModel());
    }
}
    
    private boolean cerrarVista(){
    boolean exito = true;
    int opcion = JOptionPane.showConfirmDialog(vista, 
            "Deseas cerrar la vista ?", "Paciente", 
            JOptionPane.YES_NO_CANCEL_OPTION, JOptionPane.QUESTION_MESSAGE);
    
    if (opcion == JOptionPane.YES_OPTION){
        return exito;
    }
    return !exito;
    }
    
    
   private boolean validad(){
    boolean exito = true;
    
    // Validación de campos obligatorios
    if(vista.txtNombre.getText().equals("")
            || vista.txtCURP.getText().equals("")
            || vista.txtApellidoPaterno.getText().equals("")
            || vista.txtApellidoMaterno.getText().equals("")
            || vista.txtTelefono.getText().equals("")
            || vista.txtCorreoElectronico.getText().equals("")
            || vista.txtDireccion.getText().equals("")
            || vista.txtAltura.getText().equals("")
            || vista.txtPeso.getText().equals("")){           
        JOptionPane.showMessageDialog(vista, "Todos los campos obligatorios deben ser llenados", "Error", JOptionPane.ERROR_MESSAGE);
        return false;
    }
    
    // Validación de formato de correo electrónico
    String email = vista.txtCorreoElectronico.getText();
    if(!validarFormatoCorreo(email)){
        JOptionPane.showMessageDialog(vista, "Formato de correo electrónico inválido", "Error", JOptionPane.ERROR_MESSAGE);
        vista.txtCorreoElectronico.requestFocus();
        return false;
    }
    
    return true;
}

// Método para validar formato de correo
private boolean validarFormatoCorreo(String email) {
    String regex = "^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$";
    return email.matches(regex);
}
    
    private void habilitar(){
        vista.txtNombre.setEnabled(true);
        vista.txtCURP.setEnabled(true);
        vista.txtApellidoPaterno.setEnabled(true);
        vista.txtApellidoMaterno.setEnabled(true);
        vista.rdbFemenino.setEnabled(true);
        vista.rdbMasculino.setEnabled(true);
        vista.txtTelefono.setEnabled(true);
        vista.txtCorreoElectronico.setEnabled(true);
        vista.txtDireccion.setEnabled(true);
        vista.cmbEstado.setEnabled(true);
        vista.rdbSiEnfermedad.setEnabled(true);
        //vista.txtEnfermedadCronica.setEnabled(true);
        vista.rdbNoEnfermedad.setEnabled(true);
        vista.rdbSiAlergia.setEnabled(true);
        vista.rdbNoAlergia.setEnabled(true);
        //vista.txtAlergia.setEnabled(true);
        vista.cmbGrupoSanguineo.setEnabled(true);
        vista.txtPeso.setEnabled(true);
        vista.txtAltura.setEnabled(true);
        vista.txtTelefonoEmergencia.setEnabled(true);
        vista.jdcFechaNacimiento.setEnabled(true);
        vista.jdcFechaRegistro.setEnabled(true);
    }
    
    private void deshabilitar(){
        vista.txtNombre.setEnabled(!true);
        vista.txtCURP.setEnabled(!true);
        vista.txtApellidoPaterno.setEnabled(!true);
        vista.txtApellidoMaterno.setEnabled(!true);
        vista.rdbFemenino.setEnabled(!true);
        vista.rdbMasculino.setEnabled(!true);
        vista.txtTelefono.setEnabled(!true);
        vista.txtCorreoElectronico.setEnabled(!true);
        vista.txtDireccion.setEnabled(!true);
        vista.cmbEstado.setEnabled(!true);
        vista.rdbSiEnfermedad.setEnabled(!true);
        vista.rdbNoEnfermedad.setEnabled(!true);
        vista.rdbSiAlergia.setEnabled(!true);
        vista.rdbNoAlergia.setEnabled(!true);
        vista.cmbGrupoSanguineo.setEnabled(!true);
        vista.txtPeso.setEnabled(!true);
        vista.txtAltura.setEnabled(!true);
        vista.txtTelefonoEmergencia.setEnabled(!true);
        vista.jdcFechaNacimiento.setEnabled(!true);
        vista.jdcFechaRegistro.setEnabled(!true);
    }
    
    private void limpiar(){
        vista.txtNombre.setText("");
        vista.txtCURP.setText("");
        vista.txtApellidoPaterno.setText("");
        vista.txtApellidoMaterno.setText("");
        vista.rdbFemenino.setSelected(false);
        vista.rdbMasculino.setSelected(false);
        vista.txtTelefono.setText("");
        vista.txtCorreoElectronico.setText("");
        vista.txtDireccion.setText("");
        vista.cmbEstado.setSelectedIndex(0);
        vista.rdbSiEnfermedad.setSelected(false);
        vista.rdbNoEnfermedad.setSelected(false);
        vista.rdbSiAlergia.setSelected(false);
        vista.rdbNoAlergia.setSelected(false);
        vista.cmbGrupoSanguineo.setSelectedIndex(0);
        vista.txtPeso.setText("");
        vista.txtAltura.setText("");
        vista.txtTelefonoEmergencia.setText("");
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == vista.txtCURP){
            paciente = new Paciente();
                paciente.setCurp(vista.txtCURP.getText());
                paciente = (Paciente) db.consultar(paciente);
                
                if(paciente!=null){
                    this.mostrarDatos();
                    vista.btnBuscarPaciente.setEnabled(true);
                    vista.btnEliminarPaciente.setEnabled(true);
                }
                
                else JOptionPane.showMessageDialog(vista,
                        "No se encontro el paciente con la CURP: ",
                        "Paciente", JOptionPane.INFORMATION_MESSAGE);
        }
        if(e.getSource() == vista.rdbSiAlergia){
            vista.txtAlergia.setEnabled(true);
        }
        
        if(e.getSource() == vista.rdbNoAlergia){
            vista.txtAlergia.setEnabled(false);
        }
        
        if(e.getSource() == vista.rdbSiEnfermedad){
            vista.txtEnfermedadCronica.setEnabled(true);
        }
        
        if(e.getSource() == vista.rdbNoEnfermedad){
            vista.txtEnfermedadCronica.setEnabled(false);
        }
        
        if(e.getSource() == vista.btnNuevoPaciente){
            boolean bol = true;
            this.habilitar();
            if(bol == true){
            vista.btnCancelarProceso.setEnabled(true);
            vista.btnEliminarPaciente.setEnabled(true);
            vista.btnCancelarProceso.setEnabled(true);
            vista.btnGuardarPaciente.setEnabled(true);
            vista.btnLimpiarDatos.setEnabled(true);
            bol = !bol;
            }
            vista.txtNombre.requestFocus();
        }
        if(e.getSource() == vista.btnCerrarProceso){
            if(this.cerrarVista())vista.dispose();
        }
        if(e.getSource() == vista.btnLimpiarDatos){
            this.limpiar();
        }
        if(e.getSource() == vista.btnCancelarProceso){
            this.limpiar();
            this.deshabilitar();
            vista.btnCancelarProceso.setEnabled(!true);
            vista.btnEliminarPaciente.setEnabled(!true);
            vista.btnCancelarProceso.setEnabled(!true);
            vista.btnGuardarPaciente.setEnabled(!true);
            vista.btnLimpiarDatos.setEnabled(!true);
        }
        if(e.getSource() == vista.btnGuardarPaciente){
            Paciente pac = null;
            
            if(this.validad()){
                this.guardarDatos();
                pac = (Paciente) db.consultar(paciente);
                
                if( pac == null){
                    if( db.registrar(paciente)>0){
                        
                        JOptionPane.showMessageDialog(vista, "Se registro la cotizacion con folio "
                        + paciente.getCurp()+
                                "Con exito", "Paciente",JOptionPane.INFORMATION_MESSAGE);
                        vista.tblConsultasMedicas.setModel(new DefaultTableModel());
                    } else JOptionPane.showMessageDialog(vista, "No fue posible guardarse el registro ",
                            "Paciente", JOptionPane.ERROR_MESSAGE);
                    
                } else{
                    
                    if(JOptionPane.showConfirmDialog(vista, "La CURP ya existe " +
                            vista.txtCURP.getText() + "Deseas Actualizar ?", "Paciente",
                            JOptionPane.YES_NO_OPTION,
                            JOptionPane.QUESTION_MESSAGE) == JOptionPane.YES_OPTION){
                        this.guardarDatos();
                        if(db.actualizar(paciente)>0){
                            
                            JOptionPane.showMessageDialog(vista, "Se actualizo el paciente con CURP " +
                                    paciente.getCurp()+ paciente.getNombre()+ 
                                    "Con exito", "Paciente",JOptionPane.INFORMATION_MESSAGE);
                            cargarConsultasPacientePorCurp(paciente.getCurp());
                        } else JOptionPane.showMessageDialog(vista, "No fue posible actualizar los datos ",
                            "Paciente", JOptionPane.ERROR_MESSAGE);
                    }
                }
                this.limpiar();
                this.deshabilitar();
            } else JOptionPane.showMessageDialog(vista, "Falto captar informacion");
        }
        
        if(e.getSource() == vista.btnBuscarPaciente){
            if(vista.txtCURP.getText().equals("")){
                JOptionPane.showMessageDialog(vista, "Falto ingresar la CURP",
                        "Paciente",JOptionPane.ERROR_MESSAGE);
                vista.txtCURP.requestFocus();
            }
        
        else{
                paciente = new Paciente();
                paciente.setCurp(vista.txtCURP.getText());
                paciente = (Paciente) db.consultar(paciente);
                
                if(paciente!=null){
                    this.mostrarDatos();
                    vista.btnBuscarPaciente.setEnabled(true);
                    vista.btnEliminarPaciente.setEnabled(true);
                }
                
                else JOptionPane.showMessageDialog(vista,
                        "No se encontro el paciente con la CURP: ",
                        "Paciente", JOptionPane.INFORMATION_MESSAGE);
            }
        }
        
        if(e.getSource()==vista.btnEliminarPaciente){
            if(JOptionPane.showConfirmDialog(vista, "Desea deshabilitar la CURP "
            + paciente.getCurp(), "Paciente",JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE) == JOptionPane.YES_OPTION){
                db.desActivar(paciente);
                vista.tblConsultasMedicas.setModel(new DefaultTableModel());
                this.limpiar();
            }
        }
        
        if(e.getSource() == vista.btnLimpiarDatos){
            if(vista.btnCancelarProceso.equals(true)){
                this.limpiar();
            }
        }
    }
    
    private String fechaMysql(){
        String fec = null;
        Date fechaSeleccionada = vista.jdcFechaNacimiento.getDate();
        
        if(fechaSeleccionada != null){
            SimpleDateFormat formato = new SimpleDateFormat("yyyy/MM/dd");
            fec = formato.format(fechaSeleccionada);
        }
        else JOptionPane.showMessageDialog(vista, "Es necesario seleccionar una fecha",
                "Paciente ", JOptionPane.INFORMATION_MESSAGE);
        return fec;
    }
    
    private String fechaMysqll(){
        String fec = null;
        Date fechaSeleccionada = vista.jdcFechaRegistro.getDate();
        
        if(fechaSeleccionada != null){
            SimpleDateFormat formato = new SimpleDateFormat("yyyy/MM/dd");
            fec = formato.format(fechaSeleccionada);
        }
        else JOptionPane.showMessageDialog(vista, "Es necesario seleccionar una fecha",
                "paciente1 ", JOptionPane.INFORMATION_MESSAGE);
        return fec;
    }
}
