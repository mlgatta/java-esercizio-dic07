package esdic07;

import java.util.Scanner;

public class AttoriPreferitiTest {

	public static void main(String[] args) {
		AttoriPreferiti mieiAttori = new AttoriPreferiti();
		Scanner input = new Scanner(System.in);
		
		// popolo (o inizializzo) l'ArrayList tramite input dell'utente
		System.out.println("Inserisci il nome del tuo attore preferito (oppure digita stop per terminare)");
		String attore = input.nextLine(); // il programma acquisisce il nome da aggiungere e lo salva in attore
		
		while (!attore.equals("stop")) { // fino a quando l'utente non digita "stop" può andare avanti ad inserire nomi nell'elenco
			mieiAttori.listaAttori.add(attore);
			System.out.println("Inserisci un altro nome (oppure digita stop per terminare)");
			attore = input.nextLine();
		}
		
		// stampo l'ArrayList sotto forma di elenco
		mieiAttori.stampaLista();
		
		input.close(); // terminato il programma che ricorre a Scanner, va chiusa l'istanza
		System.exit(0); // chiudo il pgramma liberando le risorse di memoria
	

	}

}
