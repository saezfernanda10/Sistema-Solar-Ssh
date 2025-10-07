/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espoch.sistemasolar;

public class Planetas {

    //atributos
    public String nombre;
    public int cantidadDeSatelites;
    public double masaKilogramos;
    public double volumenKlCubicos;
    public double diametro;
    public double distanciaMediaSol;
    public TipoPlaneta tipoPlaneta;

//implemetar metodos y crear dos objetos
    //imprimir atributos
    public void imprimirPlanetas() {

        System.out.println("nombre: " + nombre);
        System.out.println("Satelites: " + cantidadDeSatelites);
        System.out.println("masa: " + masaKilogramos);
        System.out.println("volumen: " + volumenKlCubicos);
        System.out.println("diametro: " + diametro);
        System.out.println("distancia media al sol: " + distanciaMediaSol);
        System.out.println("Tipo Planeta: " + tipoPlaneta);

    }
    //Calcular densidad del planeta

    public double CalcularLaDensidadPlaneta() {
        return masaKilogramos / volumenKlCubicos;
    }
    //Determinamos si un planeta del sistema solar se considera exterior.

    public boolean exterior() {
        double distancia = 149597870;
        boolean exterior;
        double limiteSuperior = 3.4 * distancia;
        double limiteInferior = 2.1 * distancia;
        if (distanciaMediaSol >= limiteInferior && distanciaMediaSol <= limiteSuperior) {
            exterior = true;

        } else {
            exterior = false;
        }
        return exterior;
    }

    //Imprimir la densidad de cada planeta y si el planeta es un planeta exterior del S.S
    public void imprimirLaDensidadCadaPlaneta() {

        System.out.println("La densidad del planeta es: " + CalcularLaDensidadPlaneta());
        if (exterior() == true) {
            System.out.println("El planeta es exterior del Sistema Solar");
            
        } else {
            System.out.println("El planeta NO es exterior del Sistema Solar");
        }
        System.out.println("----------------------------------");
    }
}
