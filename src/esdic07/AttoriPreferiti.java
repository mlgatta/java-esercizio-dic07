package esdic07;

import java.util.ArrayList;

public class AttoriPreferiti {
	public ArrayList<String> listaAttori = new  ArrayList<>(); // dichiaro e creo l'ArrayList di String di nome listaAttori
	
	public void stampaLista() {
		System.out.println("\nElenco Attori Preferiti");
		
		// stampo l'ArrayList sotto forma di elenco
		for (String attore : listaAttori) { 
			System.out.println("* " + attore);
		}
	}
}
