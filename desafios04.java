package Aulacondicional;

import java.util.Scanner;

public class desafios04 {

	public static void main(String[] args) {
	
		Scanner ler = new Scanner(System.in);
		int valor1;
		int valor2;
		
		System.out.print("Digite o Valor 1:  ");
		valor1= ler.nextInt();
		
		System.out.print("Digite o Valor 2:  ");
		valor2= ler.nextInt();
		
		boolean maior = valor1 > valor2;
		boolean menor = valor1 < valor2;
		boolean maiorOuigual = valor1 >= valor2;
		boolean menorOuigual = valor1 <= valor2;
		boolean igual = valor1 == valor2;
		boolean diferente = valor1 != valor2;
        
        if (valor1 > valor2)
        System.out.println("Valor 1 é maior que o Valor 2: " + maior);
        
        else if (valor1 < valor2)
        System.out.println("Valor 1 é menor que o Valor 2: " + menor);
        
        else if (valor1 <= valor2)
        System.out.println("Valor 1 é maior ou igual Valor 2: " + maiorOuigual);
        
        else if (valor1 <= valor2)
        System.out.println("Valor 1 menor ou igual Valor 2: " + menorOuigual);
        
        else if (valor1 == valor2)
        System.out.println("Valor 1 igual ao Valor 2: " + igual);
    
        else if (valor1 != valor2)
            System.out.println("Valor 1 é diferente do Valor 2: " + diferente);

        ler.close();
		
				

	}

}
