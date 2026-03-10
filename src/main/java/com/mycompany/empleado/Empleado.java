/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.empleado;
import java.util.Scanner;
/**
 *
 * @author Usuario
 */
public class Empleado {
Scanner sc = new Scanner(System.in);

private String nombre;
private int horastrab;
private double cuotahora;
private double sueldo;


public void setnombre(){
  
    System.out.println("Ingrese nombre: ");
    nombre = sc.nextLine();
  }
    
    public void sethorastrab(){
  
    System.out.println("Ingrese horas trabajadas: ");
    horastrab = sc.nextInt();
  }

    public void setcuotahora(){
  
    System.out.println("Ingrese cuota por hora: ");
    cuotahora = sc.nextDouble();
  }

    
    public void calcular(){
        sueldo = horastrab * cuotahora;
    }
    
    public String getnombre(){
        
        return (nombre);
    }
    
    public double getsueldo(){
        return(sueldo);
    }

    public static void main(String[] args) {
        Empleado emp = new Empleado();
        
        emp.setnombre();
        emp.sethorastrab();
        emp.setcuotahora();
        emp.calcular();
        
        System.out.println("nombre: "+emp.getnombre());
        System.out.println("sueldo: "+emp.getsueldo());
        
        }
}
