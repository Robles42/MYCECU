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
public class TestConsultaClinicaDB {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        ConsultaClinicaDB db = new ConsultaClinicaDB();
        ConsultaClinica cc = new ConsultaClinica();
        db.crearTabla();
        cc.setNumeroConsulta("10");
        cc.setNombre("Tilin");
        cc.setApellidoPaterno("Sech");
        cc.setApellidoMaterno("oxxo");
        cc.setEspecialidadMedica("Otorrinolaringologo");
        cc.setCedulaProfesional("12309854");
        cc.setCorreo("prueba@isste.com");
        cc.setTelefonoContacto("1234566543");
        cc.setCurp("CARM060922HNEBDRA9");
        cc.setEstado("Sinaloa");
        cc.setFechaConsulta("2025-08-13");
        cc.setHoraConsulta("22:12:37");
        cc.setDiagnosticoClinico("virus corona");
        cc.setMedicamentoRecetado("mora tapinella");
        cc.setInformacionAdicional("duerme");
        cc.setId_Paciente(1);

        db.registrar(cc);
        //db.actualizar(cc);
    }
    
}
