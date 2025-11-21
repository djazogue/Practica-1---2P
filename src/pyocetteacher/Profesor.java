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
public class Profesor {
private int id;
private String nombre;
private String apellido;
private String departamento;
private ArrayList<Materia>materias=new ArrayList(); 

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

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    public ArrayList<Materia> getMaterias() {
        return materias;
    }

    public void setMaterias(ArrayList<Materia> materias) {
        this.materias = materias;
    }


    
    Scanner ac=new Scanner(System.in);
    //metodos
    public void registrarProfesor(){
        System.out.println("\n---------------------Datos del Profesor------------\n");
        System.out.print("Ingrese su ID:");
        id=ac.nextInt();
        ac.nextLine();
        System.out.print("\nIngrese su nombre: ");
        nombre=ac.nextLine();
        System.out.print("\nIngrese su Apellido: ");
        apellido=ac.nextLine();
        System.out.print("\nIngrese su Departamento: ");
        departamento=ac.nextLine();
        System.out.print("\n------------------------------------------\n");
    }
    public void mostarProfesor(){
        System.out.println("\n---------------------DATOS DEL PROFESOR-----------------");
        System.out.println("ID: "+id+"\nNombre: "+nombre+"\nApellido: "+apellido+"\nDepartamento:"+departamento);
        System.out.println("\n========================Materias Adignadas======================");
        if (materias.isEmpty()) {
            System.out.println("No tiene materias asignadas");
        }else{
            for (Materia m: materias) {
             m.mortarar();
            }
        }
        System.out.println("\n=============================================================");
    }
    
        public void setMateria(Materia materia) {
        materias.add(materia);
            System.out.println("Materia asignada con exito");
    }
            
}
