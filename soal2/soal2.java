import java.util.InputMismatchException;
import java.util.Scanner;

abstract class Kendaraan {
    String jenisKendaraan;
    int tarif;

    Kendaraan(String jenisKendaraan, int tarif) {
        this.jenisKendaraan = jenisKendaraan;
        this.tarif = tarif;
    }

    abstract int hitungBiaya(int jam);
}

class Motor extends Kendaraan {
    Motor() {
        super("Motor", 2000);
    }

    @Override
    int hitungBiaya(int jam) {
        return tarif * jam;
    }
}

class Mobil extends Kendaraan {
    Mobil() {
        super("Mobil", 5000);
    }

    @Override
    int hitungBiaya(int jam) {
        return tarif * jam;
    }
}

class Bus extends Kendaraan {
    Bus() {
        super("Bus", 10000);
    }

    @Override
    int hitungBiaya(int jam) {
        return tarif * jam;
    }
}

public class soal2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        boolean berhasil = false;

        while (!berhasil) {
            System.out.println("1. Motor");
            System.out.println("2. Mobil");
            System.out.println("3. Bus");
            System.out.print("Pilih jenis kendaraan : ");

            try {
                int pilihan = input.nextInt();
                Kendaraan parkir;

                if (pilihan == 1) {
                    parkir = new Motor();
                } else if (pilihan == 2) {
                    parkir = new Mobil();
                } else if (pilihan == 3) {
                    parkir = new Bus();
                } else {
                    throw new IllegalArgumentException("Pilihan kendaraan tidak tersedia.");
                }

                System.out.print("Masukkan lama parkir : ");
                int jam = input.nextInt();
                if (jam <= 0) {
                    throw new IllegalArgumentException("Lama parkir harus lebih dari 0.");
                }

                int total = parkir.hitungBiaya(jam);
                System.out.println("===== STRUK PARKIR =====");
                System.out.println("Jenis kendaraan : " + parkir.jenisKendaraan);
                System.out.println("Tarif per jam : Rp" + parkir.tarif);
                System.out.println("Lama parkir : " + jam + " jam");
                System.out.println("Total biaya : Rp" + total);
                berhasil = true;
            } catch (InputMismatchException e) {
                System.out.println("Input harus berupa angka.");
                input.nextLine();
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            } finally {
                System.out.println("Proses pengecekan parkir selesai.");
            }

            if (!berhasil) {
                System.out.println("Silakan masukkan kembali data.");
            }
        }
        input.close();
    }
}