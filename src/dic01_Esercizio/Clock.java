package dic01_Esercizio;

public class Clock {
	public double orario;
	
	public void displayPartOfDay() {
		
		if (orario > 23.59) {
			
			System.out.println("Orario inesistente, inserisci altri valori!");
			
		} else if (orario >= 06.00 && orario <= 11.59) {
			
			System.out.println(orario + " Mattina, buongiorno!");
			
		} else if (orario >= 12.00 && orario <= 17.59) {
			
			System.out.println(orario + " Pomeriggio, buon pomeriggio!");
			
		} else if (orario >= 18.00 && orario <= 22.59) {
			
			System.out.println(orario + " Sera, buonasera!");
			
		} else {
			
			System.out.println(orario + " Notte, buonanotte!");
		}
	}
}
