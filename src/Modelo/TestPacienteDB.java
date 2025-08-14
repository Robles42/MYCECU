/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Modelo;
import java.sql.*;
/**
 *
 * @author marko
 */
public class TestPacienteDB {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        PacienteDB db = new PacienteDB();
        Paciente pac = new Paciente();
        db.crearTabla();
       pac.setNombre("marko");
       pac.setCurp("CARM060922HNEBDRA9");
        pac.setApellidoPaterno("Cabrales");
        pac.setApellidoMaterno("Rodriguez");
        pac.setGenero("h");
        pac.setFechaNac("2006-09-22");
        pac.setTelefono("6692341234");
        pac.setCorreo("asd@upsin.com");
        pac.setDireccion("calle nose 321");
        pac.setEstado("Sinaloa");
        pac.setFechaReg("2025-08-13");
        pac.setEnfermedad("Nada");
        pac.setGrupoSanguineo("A+");
        pac.setPeso(72.6f);
        pac.setAltura(1.78f);
        
        pac.setTelefonoEmergencia("1234567890");
        db.registrar(pac);
        
       // pac = (Paciente) db.consultar(pac);
        //if(pac.getCurp().equals("-1"))
        //    System.out.println("no se encontro registro");
        //else 
         //   System.out.println("nombre: "+ pac.getNombre() );
        //db.activar(pac);
        //db.crearTabla();
    }
    
}
