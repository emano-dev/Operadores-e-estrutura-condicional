package Aulacondicional;

import java.util.Scanner;

public class desafios05 {

	public static void main(String[] args) {
	
		Scanner ler = new Scanner(System.in);
		int valor1;
		int valor2;
		
		System.out.print("Digite o Valor 1:  ");
		valor1= ler.nextInt();

		System.out.print("Digite o Valor 2:  ");
		valor2= ler.nextInt();
		
		int somar = valor1 + valor2;
		int subtrair = valor1 - valor2;
		int dividir = valor1 / valor2;
		int multiplicar = valor1 * valor2;
		
		System.out.print("Somado: " + somar);
		
		System.out.print(" Subtraido: " + subtrair);
		
		System.out.print(" Dividido: " + dividir);
	
		System.out.print(" Multiplicado: " + multiplicar);
	
	    ler.close();
}
}

	
