/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author marko
 */
public class Paciente {
    private int id;
    private String nombre;
    private String curp;
    private String apellidoMaterno;
    private String apellidoPaterno;
    private String genero;
    private String fechaNac;
    private String telefono;
    private String correo;
    private String direccion;
    private String estado;
    private String fechaReg;
    private String enfermedad;
    private String alergia;
    private String grupoSanguineo;
    private float peso;
    private float altura;
    private String telefonoEmergencia;

    
    // Metodos constructores
    
    public Paciente(int id, String nombre, String curp, String apellidoMaterno, String apellidoPaterno, String genero, String fechaNac, String telefono, String correo, String direccion, String estado, String fechaReg, String enfermedad, String alergia, String grupoSanguineo, float peso, float altura, String telefonoEmergencia) {
        this.id = id;
        this.nombre = nombre;
        this.curp = curp;
        this.apellidoMaterno = apellidoMaterno;
        this.apellidoPaterno = apellidoPaterno;
        this.genero = genero;
        this.fechaNac = fechaNac;
        this.telefono = telefono;
        this.correo = correo;
        this.direccion = direccion;
        this.estado = estado;
        this.fechaReg = fechaReg;
        this.enfermedad = enfermedad;
        this.alergia = alergia;
        this.grupoSanguineo = grupoSanguineo;
        this.peso = peso;
        this.altura = altura;
        this.telefonoEmergencia = telefonoEmergencia;
    }
    
    public Paciente() {
        this.id = 0;
        this.nombre = "";
        this.curp = "";
        this.apellidoMaterno = "";
        this.apellidoPaterno = "";
        this.genero = "";
        this.fechaNac = "";
        this.telefono = "";
        this.correo = "";
        this.direccion = "";
        this.estado = "";
        this.fechaReg = "";
        this.enfermedad = "";
        this.alergia = "";
        this.grupoSanguineo = "";
        this.peso = 0.0f;
        this.altura = 0.0f;
        this.telefonoEmergencia = "";
    }

    

    // Metodos setters getters
    
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCurp() {
        return curp;
    }

    public void setCurp(String curp) {
        this.curp = curp;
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

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getFechaNac() {
        return fechaNac;
    }

    public void setFechaNac(String fechaNac) {
        this.fechaNac = fechaNac;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getFechaReg() {
        return fechaReg;
    }

    public void setFechaReg(String fechaReg) {
        this.fechaReg = fechaReg;
    }

    public String getEnfermedad() {
        return enfermedad;
    }

    public void setEnfermedad(String enfermedad) {
        this.enfermedad = enfermedad;
    }

    public String getAlergia() {
        return alergia;
    }

    public void setAlergia(String alergia) {
        this.alergia = alergia;
    }

    public String getGrupoSanguineo() {
        return grupoSanguineo;
    }

    public void setGrupoSanguineo(String grupoSanguineo) {
        this.grupoSanguineo = grupoSanguineo;
    }

    public float getPeso() {
        return peso;
    }

    public void setPeso(float peso) {
        this.peso = peso;
    }

    public float getAltura() {
        return altura;
    }

    public void setAltura(float altura) {
        this.altura = altura;
    }

    public String getTelefonoEmergencia() {
        return telefonoEmergencia;
    }

    public void setTelefonoEmergencia(String telefonoEmergencia) {
        this.telefonoEmergencia = telefonoEmergencia;
    }
    
}
