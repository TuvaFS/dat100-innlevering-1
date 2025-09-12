import java.util.Scanner;

public class O2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); 

        for (int i = 1; i <= 10; i++) { 
            int poeng = -1; 
            boolean gyldig = false; 
            // lager en løkke med 10 studenter, og lager en variabel for poengsum

            while (!gyldig) { 
                System.out.print("Student " + i + " poengsum: "); 

                if (!scanner.hasNextInt()) { 
                    System.out.println("FEIL: Du må skrive et heltall!"); 
                    scanner.nextLine(); 
                    continue; 
                }

                poeng = scanner.nextInt(); 

                if (poeng < 0 || poeng > 100) { 
                    System.out.println("Ugyldig poengsum, prøv igjen."); 
                } else {
                    gyldig = true; 
                }
                //Skjekker om tallet er mellom 0 og 100. Spør om nytt tall om tallet ikke er gyldig
            }

            // Bestemmer karakter basert på poengsum
            if (poeng >= 90) {
                System.out.println("Karakter: A");
            } else if (poeng >= 80) {
                System.out.println("Karakter: B");
            } else if (poeng >= 70) {
                System.out.println("Karakter: C");
            } else if (poeng >= 60) {
                System.out.println("Karakter: D");
            } else if (poeng >= 50) {
                System.out.println("Karakter: E");
            } else {
                System.out.println("Karakter: F");
            }
            // Skriver ut karakter basert på poengsummen som ble skrevet inn
        }

        scanner.close(); 
    }
}

