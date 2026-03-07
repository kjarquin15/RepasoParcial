package main;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
    	

    	        Scanner sc = new Scanner(System.in);
    	        System.out.println("=================================");
    	    	System.out.println("  PARTE 1 - CICLOS Y OPERACIONES ");
    	    	System.out.println("=================================");
    	    	out.println("\n----- EJERCICIO 1 -----");

    	        System.out.print("Ingrese n: ");
    	        int n1 = sc.nextInt();

    	        int suma = 0;

    	        for(int i = 1; i <= n1; i++){
    	            if(i % 4 == 0){
    	                suma += i;
    	            }
    	        }

    	        System.out.println("Suma: " + suma);

    	        System.out.println("\n----- EJERCICIO 2 -----");

    	        int n2 = sc.nextInt();

    	        int factorial = 1;

    	        for(int i = 1; i <= n2; i++){
    	            factorial *= i;
    	        }

    	        System.out.println("Factorial: " + factorial);


    	        System.out.println("\n----- EJERCICIO 3 -----");

    	        int n3 = sc.nextInt();

    	        int positivos = 0;
    	        int negativos = 0;
    	        int ceros = 0;

    	        for(int i = 1; i <= n3; i++){

    	            int num = sc.nextInt();

    	            if(num > 0){
    	                positivos++;
    	            }else if(num < 0){
    	                negativos++;
    	            }else{
    	                ceros++;
    	            }
    	        }

    	        System.out.println("Positivos: " + positivos);
    	        System.out.println("Negativos: " + negativos);
    	        System.out.println("Ceros: " + ceros);


    	        System.out.println("\n----- EJERCICIO 4 -----");

    	        int n4 = sc.nextInt();

    	        int suma4 = 0;
    	        int contador = 0;

    	        for(int i = 1; i <= n4; i++){

    	            if(i % 2 == 0){
    	                suma4 += i;
    	                contador++;
    	            }

    	        }

    	        double promedio = (double)suma4 / contador;

    	        System.out.println("Promedio pares: " + promedio);


    	        // EJERCICIO 5
    	        System.out.println("\n----- EJERCICIO 5 -----");

    	        int n5 = sc.nextInt();

    	        int suma5 = 0;

    	        while(n5 > 0){

    	            suma5 += n5 % 10;
    	            n5 /= 10;

    	        }

    	        System.out.println("Suma digitos: " + suma5);
    	        System.out.println("\n======================================");
    	        System.out.println(" PARTE 2 – CONDICIONES Y DIVISIBILIDAD ");
    	        System.out.println("======================================");


    	        // EJERCICIO 6
    	        System.out.println("\n----- EJERCICIO 6 -----");

    	        int n6 = sc.nextInt();

    	        if(n6 % 7 == 0 || n6 % 11 == 0){
    	            System.out.println("Multiplo de 7 o 11");
    	        }else{
    	            System.out.println("No es multiplo");
    	        }


    	        // EJERCICIO 7
    	        System.out.println("\n----- EJERCICIO 7 -----");

    	        int n7 = sc.nextInt();

    	        for(int i = 1; i <= n7; i++){

    	            if(i % 3 == 0 && i % 2 != 0){
    	                System.out.println(i);
    	            }

    	        }


    	        // EJERCICIO 8
    	        System.out.println("\n----- EJERCICIO 8 -----");

    	        int hora = sc.nextInt();

    	        if(hora >= 6 && hora < 12){
    	            System.out.println("Mañana");
    	        }else if(hora >= 12 && hora < 18){
    	            System.out.println("Tarde");
    	        }else{
    	            System.out.println("Noche");
    	        }


