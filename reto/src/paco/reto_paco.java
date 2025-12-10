package paco;

import java.util.Scanner;
import java.util.Random;

public class reto_paco {
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	Random rand = new Random();
	
	//Objetos posibles
	String[] objetos = {"perro","gato","pez","pajaro"};
	
	//Características asociadas (verbos)
	String[][] caracteristicas = {
			{"ladra","corre","bosteza"}, //perro muerto
			{"maulla","rasca"},//gato 
			{"nada", "branquea"},//pez
			{"vuela","canta"}	//pájaro 
	};
	
	//Elegir objeto al azar
	
	int Secreto = (int)(Math.random()* objetos.length);
	String objetoSecreto = objetos[Secreto];
	
	System.out.println("=== Adivina adivinanza ===");
	System.out.println("He pensado en un animal. Haz preguntas usando palabras que pienses que puedes acertar ");
	System.out.println("Las características que puedes preguntar son las siguientes: ladra, corre, bosteza, maulla, rasca, nada, branquea, vuela y canta");
	
	boolean acertado = false;
	String respuesta;
	
	//Hacemos un do while, que mientras no se acierta, nos sigue preguntando
	
	do {
		System.out.println("Dime tu pregunta o intento de acierto: ");
		respuesta = sc.next().toLowerCase();
		
	if (respuesta.equals(objetoSecreto)) {
		acertado=true;
		System.out.println("¡Correcto! Era un "+objetoSecreto+ ".");
		
	 // Si no se acierta la palabra, comprueba si la palabra es una carcaterística.
	}else {
			boolean bCaracteristicas = false;
			
			//Se recorren todas las características para ver si es alguna de ellas.
			for (int i=0; i < caracteristicas[Secreto].length; i++) {
			
				//Se compara si la característica de la palabra correcta coincide.
				if (caracteristicas[Secreto][i].equals(respuesta)) {
					
					bCaracteristicas = true;
					
				}
			}
	//Sí es característica o no.
		if(bCaracteristicas)
			System.out.println("Sí.");
		else {
			System.out.println("No.");
		}
	}
	}while(!acertado);
	
}
}


