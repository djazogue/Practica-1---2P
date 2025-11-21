/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pyocetteacher;
import java.util.Scanner;
/**
 *
 * @author Lenovot490
 */
public class PyocetTeacher {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
     Scanner ac=new Scanner(System.in);
     Profesor profesor=new Profesor();
     Materia materia=new Materia();
     Estudiante estudiante=new Estudiante();
     boolean continuar=true;
        do {
            System.out.println("_________________OPCIONES_________________");
            System.out.println("1.- Datos del Docente");
            System.out.println("2.- Datos de la materia");
            System.out.println("3.- ASisgnar materia");
            System.out.println("4.- Asignar Estudiantes");
            System.out.println("5.- Mostar datos");
            System.out.println("6.- Salir");
            int n=ac.nextInt();
            ac.nextLine();
            switch(n){
                case 1: 
                    profesor.registrarProfesor();
                    break;
                case 2:
                    materia=new Materia();
                    materia.registrarMateria();
                    break;
                case 3:
                    profesor.setMateria(materia);
                    break;
                case 4:
                    if (profesor.getMaterias().isEmpty()) {
                        System.out.println("No existe materias ingresadas");  
                    }else{
                        for (int i = 0;i<profesor.getMaterias().size(); i++) {
                        Materia m=profesor.getMaterias().get(i);
                            System.out.println((i+1)+".-"+m.getNRC()+" "+m.getNombre());
                        }
                    }
                    int opc=ac.nextInt();
                    if (opc>0 && opc<=profesor.getMaterias().size()) {
                        Materia selec=profesor.getMaterias().get(opc-1);
                        boolean si=true;
                        while(si){
                        estudiante=new Estudiante();
                        estudiante.registrarEstudiantes();
                        estudiante.promedios();
                        selec.addEstudiante(estudiante);
                            System.out.println("Desea agreagar otro estudiante? \nsi=1 o no=2");
                            int ns=ac.nextInt();
                            if (ns==2) {
                                si=false;
                                
                            }
                        }
                        break;
                    }
                    
                case 5:
                    if (profesor!=null && materia!=null) {
                        profesor.mostarProfesor();
                    }else{
                        System.out.println("Datos insuficientes");
                    }
                    break;
                case 6:
                     continuar=false;
                     System.out.println("PROGRAMA FINALIZADO");
                     break;
                    
                default:
                    System.out.println("OPCION INVALIDAD");
                    break;
            
            
            }
            
        } while (continuar);
     
     
     
     
    }
    
    
}
