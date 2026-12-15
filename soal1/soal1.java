import java.util.InputMismatchException;
import java.util.Scanner;

public class soal1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("1. Kucing");
        System.out.println("2. Anjing ");
        System.out.print("masukkan pilihan : ");
        try {
            int pilihan = input.nextInt();
            Hewan hewan;

            if (pilihan == 1) {
                hewan = new Kucing();
            } else if (pilihan == 2) {
                hewan = new Anjing();
            } else {
                System.out.println("pilihan hewan tidak tersedia.");
                return;
            }

            System.out.println("hewan yang dipilih : " + hewan.getClass().getSimpleName());
            System.out.println("Suara hewan : " + hewan.suara());
        } catch (InputMismatchException e) {
            System.out.println("Terjadi kesalahan!");
            System.out.println("input harus berupa angka.");
        } finally {
            input.close();
        }
    }
}

abstract class Hewan {
    abstract String suara();
}

class Kucing extends Hewan {
    @Override
    String suara() {
        return "meong meong";
    }
}

class Anjing extends Hewan {
    @Override
    String suara() {
        return "guk guk";
    }
}
