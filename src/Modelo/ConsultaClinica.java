/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author marko
 */
public class ConsultaClinica {
    private String numeroConsulta;
    private String nombre;
    private String apellidoMaterno;
    private String apellidoPaterno;
    private String especialidadMedica;
    private String cedulaProfesional;
    private String correo;
    private String telefonoContacto;
    private String curp;
    private String estado;
    private String fechaConsulta;
    private String horaConsulta;
    private String diagnosticoClinico;
    private String medicamentoRecetado;
    private String informacionAdicional;
    private int id_Paciente;
    
    public ConsultaClinica(String numeroConsulta,String nombre, String apellidoMaterno, String apellidoPaterno, String especialidadMedica, String cedulaProfesional, String correo, String telefonoContacto, String curp, String estado, String fechaConsulta, String horaConsulta, String diagnosticoClinico, String medicamentoRecetado, String informacionAdicional, int id_Paciente) {
        this.numeroConsulta = numeroConsulta;
        this.nombre = nombre;
        this.apellidoMaterno = apellidoMaterno;
        this.apellidoPaterno = apellidoPaterno;
        this.especialidadMedica = especialidadMedica;
        this.cedulaProfesional = cedulaProfesional;
        this.correo = correo;
        this.telefonoContacto = telefonoContacto;
        this.curp = curp;
        this.estado = estado;
        this.fechaConsulta = fechaConsulta;
        this.horaConsulta = horaConsulta;
        this.diagnosticoClinico = diagnosticoClinico;
        this.medicamentoRecetado = medicamentoRecetado;
        this.informacionAdicional = informacionAdicional;
        this.id_Paciente = id_Paciente;
    }
    
    public ConsultaClinica() {
        this.numeroConsulta = "";
        this.nombre = "";
        this.apellidoMaterno = "";
        this.apellidoPaterno = "";
        this.especialidadMedica = "";
        this.cedulaProfesional = "";
        this.correo = "";
        this.telefonoContacto = "";
        this.curp = "";
        this.estado = "";
        this.fechaConsulta = "";
        this.horaConsulta = "";
        this.diagnosticoClinico = "";
        this.medicamentoRecetado = "";
        this.informacionAdicional = "";
        this.id_Paciente = -1;
    }

    public String getNumeroConsulta() {
        return numeroConsulta;
    }

    public void setNumeroConsulta(String numeroConsulta) {
        this.numeroConsulta = numeroConsulta;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    
    public String getApellidoMaterno() {
        return apellidoMaterno;
    }

    public void setApellidoMaterno(String apellidoMaterno) {
        this.apellidoMaterno = apellidoMaterno;
    }

    public String getApellidoPaterno() {
        return apellidoPaterno;
    }

    public void setApellidoPaterno(String apellidoPaterno) {
        this.apellidoPaterno = apellidoPaterno;
    }

    public String getEspecialidadMedica() {
        return especialidadMedica;
    }

    public void setEspecialidadMedica(String especialidadMedica) {
        this.especialidadMedica = especialidadMedica;
    }

    public String getCedulaProfesional() {
        return cedulaProfesional;
    }

    public void setCedulaProfesional(String cedulaProfesional) {
        this.cedulaProfesional = cedulaProfesional;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getTelefonoContacto() {
        return telefonoContacto;
    }

    public void setTelefonoContacto(String telefonoContacto) {
        this.telefonoContacto = telefonoContacto;
    }

    public String getCurp() {
        return curp;
    }

    public void setCurp(String curp) {
        this.curp = curp;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getFechaConsulta() {
        return fechaConsulta;
    }

    public void setFechaConsulta(String fechaConsulta) {
        this.fechaConsulta = fechaConsulta;
    }

    public String getHoraConsulta() {
        return horaConsulta;
    }

    public void setHoraConsulta(String horaConsulta) {
        this.horaConsulta = horaConsulta;
    }

    public String getDiagnosticoClinico() {
        return diagnosticoClinico;
    }

    public void setDiagnosticoClinico(String diagnosticoClinico) {
        this.diagnosticoClinico = diagnosticoClinico;
    }

    public String getMedicamentoRecetado() {
        return medicamentoRecetado;
    }

    public void setMedicamentoRecetado(String medicamentoRecetado) {
        this.medicamentoRecetado = medicamentoRecetado;
    }

    public String getInformacionAdicional() {
        return informacionAdicional;
    }

    public void setInformacionAdicional(String informacionAdicional) {
        this.informacionAdicional = informacionAdicional;
    }

    public int getId_Paciente() {
        return id_Paciente;
    }

    public void setId_Paciente(int id_Paciente) {
        this.id_Paciente = id_Paciente;
    }
    
}
