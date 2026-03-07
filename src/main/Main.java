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
    	        System.out.println("\n======================================");
    	        System.out.println(" PARTE 3 – USO DE SWITCH ");
    	        System.out.println("======================================");


    	        // EJERCICIO 9
    	        System.out.println("\n----- EJERCICIO 9 -----");

    	        int num = sc.nextInt();

    	        switch(num){

    	            case 1:
    	                System.out.println("I");
    	                break;

    	            case 2:
    	                System.out.println("II");
    	                break;

    	            case 3:
    	                System.out.println("III");
    	                break;

    	            case 4:
    	                System.out.println("IV");
    	                break;

    	            case 5:
    	                System.out.println("V");
    	                break;

    	            default:
    	                System.out.println("Numero invalido");

    	        }


    	        // EJERCICIO 10
    	        System.out.println("\n----- EJERCICIO 10 -----");

    	        System.out.println("1 Sumar");
    	        System.out.println("2 Restar");
    	        System.out.println("3 Multiplicar");

    	        int opcion = sc.nextInt();

    	        int a = sc.nextInt();
    	        int b = sc.nextInt();

    	        switch(opcion){

    	            case 1:
    	                System.out.println(a + b);
    	                break;

    	            case 2:
    	                System.out.println(a - b);
    	                break;

    	            case 3:
    	                System.out.println(a * b);
    	                break;
    	        }
    	    }
    System.out.println("\n======================================");
    System.out.println(" PARTE 4 – ANALISIS NUMERICO ");
    System.out.println("======================================");


    // EJERCICIO 11
    System.out.println("\n----- EJERCICIO 11 -----");

    int a11 = sc.nextInt();
    int b11 = sc.nextInt();

    int mayor = Math.max(a11, b11);
    int menor = Math.min(a11, b11);
    int diferencia = Math.abs(a11 - b11);

    System.out.println("Mayor: " + mayor);
    System.out.println("Menor: " + menor);
    System.out.println("Diferencia: " + diferencia);


    // EJERCICIO 12
    System.out.println("\n----- EJERCICIO 12 -----");

    int n12 = sc.nextInt();

    for(int i = 1; i <= 10; i++){
        System.out.println(n12 + " / " + i + " = " + (n12/(double)i));
    }


    // EJERCICIO 13
    System.out.println("\n----- EJERCICIO 13 -----");

    int n13 = sc.nextInt();
    int contador = 0;

    while(n13 > 0){

        int digito = n13 % 10;

        if(digito % 2 == 0){
            contador++;
        }

        n13 /= 10;
    }

    System.out.println("Cantidad de digitos pares: " + contador);


    // EJERCICIO 14
    System.out.println("\n----- EJERCICIO 14 -----");

    int n14 = sc.nextInt();

    int suma14 = 0;
    int i = 1;

    while(suma14 < n14){

        suma14 += i;
        i++;

    }

    if(suma14 == n14){
        System.out.println("Es triangular");
    }else{
        System.out.println("No es triangular");
    }


    // EJERCICIO 15
    System.out.println("\n----- EJERCICIO 15 -----");

    int n15 = sc.nextInt();

    int suma15 = 0;
    int contador15 = 0;

    for(int j = 1; j <= n15; j++){

        int num = sc.nextInt();

        if(num < 0){
            suma15 += num;
            contador15++;
        }

    }

    if(contador15 > 0){
        System.out.println("Promedio: " + (double)suma15/contador15);
    }else{
        System.out.println("No hay negativos");
    }
    System.out.println("\n======================================");
    System.out.println(" PARTE 5 – PATRONES Y TRANSFORMACIONES ");
    System.out.println("======================================");


    // EJERCICIO 16
    System.out.println("\n----- EJERCICIO 16 -----");

    int n16 = sc.nextInt();

    for(int k = 1; k <= n16; k++){
        System.out.println(k * 6);
    }


    // EJERCICIO 17
    System.out.println("\n----- EJERCICIO 17 -----");

    int n17 = sc.nextInt();

    while(n17 % 2 == 0){
        n17 /= 2;
    }

    if(n17 == 1){
        System.out.println("Es potencia de 2");
    }else{
        System.out.println("No es potencia de 2");
    }


    // EJERCICIO 18
    System.out.println("\n----- EJERCICIO 18 -----");

    int n18 = sc.nextInt();
    int invertido = 0;

    while(n18 > 0){

        int digito = n18 % 10;
        invertido = invertido * 10 + digito;

        n18 /= 10;
    }

    System.out.println("Numero invertido: " + invertido);


    // EJERCICIO 19
    System.out.println("\n----- EJERCICIO 19 -----");

    int n19 = sc.nextInt();

    int suma19 = (n19*(n19+1))/2;

    if(suma19 % 2 == 0){
        System.out.println("La suma es par");
    }else{
        System.out.println("La suma es impar");
    }
    // EJERCICIO 20
    System.out.println("\n----- EJERCICIO 20 -----");
    double c = sc.nextDouble();
    double f = (c * 9/5) + 32;
    System.out.println("Fahrenheit: " + f);
    	}
System.out.println("\n======================================");
System.out.println(" PARTE 5 – PATRONES Y TRANSFORMACIONES ");
System.out.println("======================================");


// EJERCICIO 16
System.out.println("\n----- EJERCICIO 16 -----");

int n16 = sc.nextInt();

for(int k = 1; k <= n16; k++){
    System.out.println(k * 6);
}


// EJERCICIO 17
System.out.println("\n----- EJERCICIO 17 -----");

int n17 = sc.nextInt();

while(n17 % 2 == 0){
    n17 /= 2;
}

if(n17 == 1){
    System.out.println("Es potencia de 2");
}else{
    System.out.println("No es potencia de 2");
}


// EJERCICIO 18
System.out.println("\n----- EJERCICIO 18 -----");

int n18 = sc.nextInt();
int invertido = 0;

while(n18 > 0){

    int digito = n18 % 10;
    invertido = invertido * 10 + digito;

    n18 /= 10;
}

System.out.println("Numero invertido: " + invertido);


// EJERCICIO 19
System.out.println("\n----- EJERCICIO 19 -----");

int n19 = sc.nextInt();

int suma19 = (n19*(n19+1))/2;

if(suma19 % 2 == 0){
    System.out.println("La suma es par");
}else{
    System.out.println("La suma es impar");
}


// EJERCICIO 20
System.out.println("\n----- EJERCICIO 20 -----");

double c = sc.nextDouble();

double f = (c * 9/5) + 32;

System.out.println("Fahrenheit: " + f);
} 
}