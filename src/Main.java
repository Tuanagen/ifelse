import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Not 1: ");
        int sayi1 = input.nextInt();

        System.out.print("Not 2: ");
        int sayi2 = input.nextInt();

        double sonnot1 = sayi1 * 0.4;
        double sonnot2 = sayi2 * 0.6;

        double ortalama = sonnot1 + sonnot2;

        if (ortalama > 75) {
            System.out.println("geçti");
        } else {
            System.out.println("kaldı");
        }
    }
}

