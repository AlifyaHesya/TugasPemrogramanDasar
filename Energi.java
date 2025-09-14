import java.util.Scanner;

public class Energi {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        int massa, kecepatan, ketinggian;
        double energiKinetik, energiPotensial, energiMekanik;


        System.out.print("Masukkan massa (kg): ");
        massa = in.nextInt();

        System.out.print("Masukkan kecepatan (m/s): ");
        kecepatan = in.nextInt();

        System.out.print("Masukkan ketinggian (m): ");
        ketinggian = in.nextInt();

        energiKinetik = 0.5 * massa * kecepatan * kecepatan;
        energiPotensial = massa * 10 * ketinggian;
        energiMekanik = energiKinetik + energiPotensial;

        System.out.println("Energi Kinetik: " + energiKinetik + " Joule");
        System.out.println("Energi Potensial: " + energiPotensial + " Joule");
        System.out.println("Energi Mekanik: " + energiMekanik + " Joule");
    }

}
