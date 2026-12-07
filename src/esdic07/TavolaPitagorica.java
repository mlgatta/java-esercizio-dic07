package esdic07;

public class TavolaPitagorica {

	public static void main(String[] args) {
		int righe;
		int colonne;
		
		// calcolo le righe
		for (righe = 1; righe <= 10; righe ++) {
			System.out.println();
			
			// calcolo le colonne
			for (colonne = 1; colonne <= 10; colonne++) {
				
				// in base alla lunghezza dei numeri, do i giusti spazi per impaginare in una tabella
				if (righe * colonne < 10) {
					System.out.print("   ");
				} else if (righe * colonne < 100) {
					System.out.print("  ");
				} else {
					System.out.print(" ");
				}
				
				System.out.print(righe * colonne);
			}
			
			System.out.println(); // stampo il risultato del ciclo
			
		}
	}

}


/* // stampo le righe
for (righe = 1; righe <= 10; righe++) {
	System.out.println();	
			
	// stampo le colonne 
	for (colonne = 1; colonne <= 10; colonne++) {
		System.out.print("    " + righe * colonne);
	}	
	
	System.out.println();
} */