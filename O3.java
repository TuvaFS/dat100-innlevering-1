import java.util.Scanner;

public class O3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("tall: ");
        int n = scanner.nextInt();
        
        if (n <= 0) {
            System.out.println("Må være større enn 0");
        } else {
            long fakultet = 1;
            for (int i = 1; i <= n; i++) {
                fakultet *= i;
            }
            System.out.println(n + "! = " + fakultet);
        }
        // bruker en scanner til å lese inn et tall. Lager en løkke med tallene mellom 1 og n.og multipliserer disse.
        
        scanner.close();
    }
}

