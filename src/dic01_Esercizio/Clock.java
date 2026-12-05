package dic01_Esercizio;

public class Clock {
	public double orario;
	
	public void displayPartOfDay() {
		
		if (orario >= 6.00 && orario <= 12.00) {
			System.out.println(orario + " Mattina");
		} else if (orario >= 12.00 && orario < 18.00) {
			System.out.println(orario + " Pomeriggio");
		} else if (orario >= 18.00 && orario < 23.00) {
            System.out.println(orario + " Sera");
        } else if ((orario >= 23.00 && orario <= 23.59) || (orario >= 0.00 && orario < 6.00)) {
            System.out.println(orario + " Notte");
        } else {
        	System.out.println("Orario inesistente, inserisci altri valori!");
        }
	}
}