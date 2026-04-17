package Operaciones;

import javax.swing.*;

public class Operacion {

    public static int[][] llenarMatriz(int filas, int columnas){
        //Declarar e Inicializar
        int [][] matriz = new int[filas][columnas];

        //Ciclo (Llenar Arreglo)
        for(int indiceFilas = 0; indiceFilas < filas; indiceFilas++){
            for(int indeceColumnas = 0; indeceColumnas < columnas; indeceColumnas++){
                String input = JOptionPane.showInputDialog(
                        "Ingrese el dato en la posicion ["+indiceFilas+"]["+indeceColumnas+"]:"
                );
                matriz[indiceFilas][indeceColumnas] = Integer.parseInt(input);
            }
        }
        return matriz;
    }

    public static void imprimirMatriz(int[][] matriz){
        StringBuilder salida = new StringBuilder();
        int tamanoFilas = matriz.length;
        int tamanoColumnas = matriz[0].length;

        for(int indiceFilas = 0; indiceFilas < tamanoFilas; indiceFilas++){
            for (int indiceColumnas = 0; indiceColumnas < tamanoColumnas; indiceColumnas++){
                salida.append(String.format("%-5d", matriz[indiceFilas][indiceColumnas]));
            }
            salida.append("\n");
        }

        JOptionPane.showMessageDialog(null, salida.toString());
    }

}
