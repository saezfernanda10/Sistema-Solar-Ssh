/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package ec.edu.espoch.sistemasolar;

public class SistemaSolar {

    public static void main(String[] args) {
        Planetas planetaUno=new Planetas();
        planetaUno.nombre="Tierra";
        planetaUno.cantidadDeSatelites=10;
        planetaUno.masaKilogramos=9.4;
        planetaUno.volumenKlCubicos=5.6;
        planetaUno.diametro=348;
        planetaUno.distanciaMediaSol=327;
        planetaUno.tipoPlaneta=TipoPlaneta.TERRETRE;
        
        planetaUno.imprimirPlanetas();
        planetaUno.imprimirLaDensidadCadaPlaneta();
        
        Planetas planetaDos=new Planetas();
        
        planetaDos.nombre="Saturno";
        planetaDos.cantidadDeSatelites=20;
        planetaDos.masaKilogramos=7.2;
        planetaDos.volumenKlCubicos=4.8;
        planetaDos.diametro=219;
        planetaDos.distanciaMediaSol=475;
        planetaDos.tipoPlaneta=TipoPlaneta.GASEOSO;
        
        planetaDos.imprimirPlanetas();
        planetaDos.imprimirLaDensidadCadaPlaneta();
        
        
        
    }
}
