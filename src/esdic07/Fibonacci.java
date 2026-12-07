package esdic07;

public class Fibonacci {
	
	public void mostraSequenza() {
		
		System.out.print(0);
		
		for (int a = 0, b= 1; b < 100;) {
			
			System.out.print(" " + b);
			int c = a + b;
			a = b;
			b = c;
		}
		
		System.out.println();
		
	}
}
