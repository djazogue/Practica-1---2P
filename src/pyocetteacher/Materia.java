/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pyocetteacher;
import java.util.Scanner;
import java.util.ArrayList;
/**
 *
 * @author Lenovot490
 */
public class Materia {
    private String NRC;
    private String nombre;
    private int horas;
    private String carrera;
    private ArrayList<Estudiante>estudiantes=new ArrayList();
    
    Scanner ac= new Scanner(System.in);

    public String getNRC() {
        return NRC;
    }

    public void setNRC(String NRC) {
        this.NRC = NRC;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getHoras() {
        return horas;
    }

    public void setHoras(int horas) {
        this.horas = horas;
    }

    public String getCarrera() {
        return carrera;
    }

    public void setCarrera(String carrera) {
        this.carrera = carrera;
    }

    public ArrayList<Estudiante> getEstudiantes() {
        return estudiantes;
    }

    public void setEstudiantes(ArrayList<Estudiante> estudiantes) {
        this.estudiantes = estudiantes;
    }
    
    //metodos
    public void registrarMateria(){
        System.out.println("\n----------------Ingreso de Datos-------------------");
        System.out.print("Ingrese el nrc: ");
        NRC=ac.nextLine();
        System.out.print("\nIngrese el nombre de la materia: ");
        nombre=ac.nextLine();
        System.out.print("\nIngrese el numero de horas: ");
        horas=ac.nextInt();
        ac.nextLine();
        System.out.print("\nIngrese la carrera: ");
        carrera=ac.nextLine();
        System.out.println("\n---------------------------------------------------");
    }
    
    public void addEstudiante(Estudiante estudiante){
        estudiantes.add(estudiante);
        System.out.println("Estudiantes Agregados");
    }
    public void mortarar(){
        System.out.println("\n----------------DATOS DE MATERIAS----------------");
        System.out.println("NRC: "+NRC+"\nMateria: "+nombre+"\nNumero de Horas: "+horas+"\nCarrera: "+carrera);
        if (estudiantes.isEmpty()) {
            System.out.println("No Existe materias asignadas");
        }else{
            for (Estudiante es:estudiantes) {
                es.mostrarEstudiante();
            }
        }
        System.out.println("\n----------------------------------------------------");
    }
    
}
