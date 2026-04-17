import Operaciones.Operacion;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        /*
        //Declaracion
        int [][] matrizDeNumeros;
        String matrizDeTexto [][];

        //Inicializacion
        matrizDeNumeros = new int[3][5];
        matrizDeTexto = new String[2][2];


        //Declaracion e Inicializacion
        double [][] pesos = new double[6][10];
        pesos[0][0] = 2.5;
        pesos[4][7] = 5.6;

        double elemento1 = pesos[0][0];
        System.out.println("elemento1 = " + elemento1);

        System.out.println("elemento2 =" +  pesos[4][7]);


        char abecedario [][] = new char[6][8];


        // Incializacion de Matrices - Harcode
        int tabla1[][] = {  {1,3,4} , {4,5,6} };

        int filasTabla1 = tabla1.length; // 2
        int columnasTabla1 = tabla1[0].length; // 3

        System.out.println("filasTabla1 = " + filasTabla1);
        System.out.println("columnasTabla1 = " + columnasTabla1);

        */

        int numeroFilas = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el numero de Filas"));
        int numeroColumnas = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el numero de Columnas"));

        int[][] matriz = Operacion.llenarMatriz(numeroFilas, numeroColumnas);
        Operacion.imprimirMatriz(matriz);



    }
}