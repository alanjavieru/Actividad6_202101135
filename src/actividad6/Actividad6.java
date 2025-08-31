package actividad6;

import java.util.Scanner;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.IOException;
import java.io.BufferedReader;

public class Actividad6 {

    // Función recursiva para hallar la suma de 1 hasta n 
    public static int sumaRecursiva(int n) {
        if (n <= 1) {
            return n;
        }
        return n + sumaRecursiva(n - 1);

    }

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        // Solicitar valor n al usuario 
        System.out.println("Ingrese el valor de n: ");
        int n = teclado.nextInt();

        //Calculo de suma 
        int resultado = sumaRecursiva(n);

        // Crear texto 
        String texto = "La suma de 1 hasta " + n + " es: " + resultado;
        
        
        // Escribir archivo 
        try {
            FileWriter writer = new FileWriter("202101135.txt");
            writer.write(texto);
            writer.close();
            System.out.println("Resultado guardado en 202101135.txt");

        } catch (IOException e) {
            System.out.println("Error al escribir el archivo: " + e.getMessage());
        }

        //Leer y mostrar el archivo 
        try {
            BufferedReader reader = new BufferedReader(new FileReader("202101135.txt"));
            String linea = reader.readLine();
            System.out.println("Contenido del archivo");
            System.out.println(linea);
            reader.close();

        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }
        teclado.close();
    }

}
