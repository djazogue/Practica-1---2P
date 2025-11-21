/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pyocetteacher;
import java.util.Scanner;
/**
 *
 * @author Lenovot490
 */
public class Estudiante {
   private String nombre;
   private String apellido;
   private String id;
   private double promedio;
   private String estado;
   private double nota1;
   private double nota2;
   private double nota3;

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

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public double getPromedio() {
        return promedio;
    }

    public void setPromedio(double promedio) {
        this.promedio = promedio;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public double getNota1() {
        return nota1;
    }

    public void setNota1(double nota1) {
        this.nota1 = nota1;
    }

    public double getNota2() {
        return nota2;
    }

    public void setNota2(double nota2) {
        this.nota2 = nota2;
    }

    public double getNota3() {
        return nota3;
    }

    public void setNota3(double nota3) {
        this.nota3 = nota3;
    }
    
   
   Scanner ac=new Scanner(System.in);
   //metodos
   public void registrarEstudiantes(){
       System.out.println("==================================================");
       System.out.print("Ingrese el nombre: ");
       nombre=ac.nextLine();
       System.out.print("\nIngrese su apellido: ");
       apellido=ac.nextLine();
       System.out.print("\nIngrese su ID: ");
       id=ac.nextLine();
       System.out.print("\nIngrese su nota 1: ");
       nota1=ac.nextDouble();
       ac.nextLine();
       System.out.print("\n Ingrese su nota 2: ");
       nota2=ac.nextDouble();
       ac.nextLine();
       System.out.print("\nIngrese su nota 3: ");
       nota3=ac.nextDouble();
       ac.nextLine();
       System.out.println("===================================================");
   }
   
   public void promedios(){
       promedio=(nota1+nota2+nota3)/3;
       if (promedio>=14 ) {
           estado="Aprobado";
       }else{
           estado="Reprobado";
       }
  
   }
   
   public void mostrarEstudiante(){
       System.out.println("==================================");
       System.out.println("Nombre: "+nombre);
       System.out.println("Apellido: "+apellido);
       System.out.println("Id: "+id);
       System.out.printf("Promedio: %.2f\n",promedio);
       System.out.println("Estado: "+estado);
       System.out.println("===================================");
   }
}
