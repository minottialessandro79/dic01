package dic01_Esercizio;

public class Clock {
	public double orario;
	
	public void displayPartOfDay() {
		
		if (orario < 0 || orario >= 24 || (orario * 100) % 100 >= 60) {
	            System.out.println("Orario inesistente");
	        }
	        else if (orario >= 6.00 && orario < 12.00) {
	            System.out.println("Mattina");
	        }
	        else if (orario >= 12.00 && orario < 18.00) {
	            System.out.println("Pomeriggio");
	        }
	        else if (orario >= 18.00 && orario < 23.00) {
	            System.out.println("Sera");
	        }
	        else {
	            System.out.println("Notte");
	        }
	}
}