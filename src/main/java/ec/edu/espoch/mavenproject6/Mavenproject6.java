/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package ec.edu.espoch.mavenproject6;

import static java.time.Clock.system;
import java.util.Scanner;


/**
 *
 * @author SO_LAB1_PC21
 */
public class Mavenproject6 {

    public static void main(String[] args) {
       
        /*
        while (con<6) {
            System.out.println(multi + " x" + con + "=" + (multi * con));
            con=con+1;
        }
        do {            
             System.out.println(multi + " x" + con + "=" + (multi * con));
            con=con+1;
        } while (con<1);
            
            
            
            
    } 
        Scanner leer = new Scanner(System.in );
            
            int cont=0;
            double pMax=0.0;
            for (int i = 1;i < 6; i++) {
                System.out.println("ingrese el peso:");
                double peso=leer.nextDouble();
                if (peso>=50.0) {
                    cont=cont+1;
                    if (peso<pMax) {
                        pMax=peso;
                        
                    }
                }
            }
                System.out.println("N sacos: "+con);
                System.err.println("peso Maximo:"+pMax);
        
        int [] notas;
        notas=new int[4];
        notas[3]=10;
        notas[2]=5;
        notas[1]=6;
        notas[0]=7;
        
    Scanner entrada=new scanner( System.in);
    //declarar
    int[] notas=new  int[4];
        for (int i = 0; i < notas.length; i++) {
            notas[i]=entrada.nextInt();
           
        }
        for (int i = 0; i < notas.length; i++) {
             System.out.println("valor"+i+":"+notas[i]);
            
        }
        */
        Scanner entradas=new Scanner(System.in);
        int[] ventas=new int[7];
        int valortotal=0;
    
        double promedioventas=0.0;
        System.out.println("ingrese los valores de ventas:");
        for (int i = 0; i < ventas.length; i++) {
            ventas[i]=entradas.nextInt();
            valortotal=valortotal+ventas[i];
        }
        for (int i = 0; i < ventas.length; i++) {
            System.out.println("ventas"+i+":"+ventas[i]);
        }
        for (int i = 0; i < ventas.length; i++) {
            
        }
        if (ventas[i]>valorMaximo) {
            valorMaximo = ventas[i];
        }
        if (ventas[i]>promedio) {
            ventasSuperiorpromedio++;
        }
       promedioventas=valortotal/ventas.length;
        System.out.println("valor total:"+valortotal);
        
        System.out.println("promedio ventas:"+(valortotal/ventas.length
                ));
        System.out.println("valor maximo:"+ valorMaximo);
        System.out.println("N. dias superio promedio:"+ ventasSuperiorPromedio);
            }
}
