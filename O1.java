import java.util.Scanner;
import java.util.Locale;
// Henter inn scanner og locale klassen
public class O1 {
    public static void main(String[]args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Skriv inn bruttoinntekt (kr): ");
        // Lager et input der man kan skrive inn bruttoinntekt

        if (!scanner.hasNextDouble()) {
            System.out.println("Ugyldig input. ");
            return;
        }
        //skjekker om det er et gyldig input. Et gyldig input vil være en double.

        double income = scanner.nextDouble();
        // Leser hvilket tall som blir skrevet inn og lagrer det i en variabel

        double[] lower = {217400, 306050, 697150, 942400, 1410750};
        // Lager en array med de nederste grensene

        double[] rates = {0.017, 0.04, 0.137, 0.167, 0.177};
        // Lager en array av prosentene

        double tax = 0.0;
        // Lager variabel for skatten som skal betales

        for (int i = 0; i < lower.length; i++) {
            double lowerBound = lower[i];
            double upperBound = (i < lower.length - 1) ? lower[i + 1] : Double.POSITIVE_INFINITY;
            // Setter nedre og øvre grense for trinnet

            double taxable = Math.max(0.0, Math.min(income, upperBound) - lowerBound);
            // Regner ut hvor mye av inntekten som er innenfor trinnet

            if (taxable > 0) {
                tax += taxable * rates[i];
            }
            //
        }
            System.out.printf("Trinnskatt: kr %.2f%n", tax);
    
    }
}
