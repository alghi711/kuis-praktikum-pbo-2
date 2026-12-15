// Soal 3 - Jasa pengiriman barang
import java.util.InputMismatchException;
import java.util.Scanner;

public class soal3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Pengiriman[] layanan = {new Reguler(), new Express(), new ExpressPremium()};
        int jumlah = 0;
        int pendapatan = 0;
        int pilihan = -1;

        while (pilihan != 0) {
            System.out.print("1. Reguler\n2. Express\n3. Express Premium\n0. Keluar\nPilih layanan : ");
            if (!input.hasNext()) {
                break;
            }
            boolean bacaBerat = false;
            try {
                pilihan = input.nextInt();
                if (pilihan == 0) {
                    break;
                }

                Pengiriman paket = layanan[pilihan - 1];
                input.nextLine();
                System.out.print("Nama pelanggan : ");
                String nama = input.nextLine();
                System.out.print("Berat barang : ");
                bacaBerat = true;
                int berat = input.nextInt();
                int total = paket.hitungBiaya(berat);

                System.out.println("===== STRUK PENGIRIMAN =====");
                System.out.println("Nama pelanggan : " + nama);
                System.out.println("Jenis layanan : " + paket.namaLayanan);
                System.out.println("Berat barang : " + paket.berat + " kg");
                System.out.println("Tarif per kg : Rp" + paket.tarif);
                System.out.println("Biaya tambahan : Rp" + paket.tambahan);
                System.out.println("Total biaya : Rp" + total);

                jumlah++;
                pendapatan += total;
                System.out.println("Transaksi berhasil.");
            } catch (InputMismatchException e) {
                if (bacaBerat) {
                    System.out.println("Berat barang harus berupa bilangan bulat.");
                } else {
                    System.out.println("Pilihan layanan harus berupa bilangan bulat.");
                }
                System.out.println("Transaksi gagal.");
                input.nextLine();
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Pilihan layanan tidak tersedia.");
                System.out.println("Transaksi gagal.");
            } catch (Exception e) {
                System.out.println(e.getMessage());
                System.out.println("Transaksi gagal.");
            } finally {
                if (pilihan != 0) {
                    System.out.println("Proses transaksi selesai.");
                }
            }
        }

        System.out.println("Jumlah transaksi berhasil : " + jumlah);
        System.out.println("Total pendapatan : Rp" + pendapatan);
        System.out.println("Terima kasih. Program selesai.");
        input.close();
    }
}
abstract class Pengiriman {
    String namaLayanan;
    int berat;
    int tarif;
    int tambahan;

    Pengiriman(String namaLayanan, int tarif, int tambahan) {
        this.namaLayanan = namaLayanan;
        this.tarif = tarif;
        this.tambahan = tambahan;
    }
    void cekBerat(int berat) throws Exception {
        if (berat < 1) {
            throw new Exception("Berat barang minimal 1 kg.");
        }
        if (berat > 50) {
            throw new Exception("Berat barang tidak boleh lebih dari 50 kg.");
        }
        this.berat = berat;
    }

    abstract int hitungBiaya(int berat) throws Exception;
}

class Reguler extends Pengiriman {
    Reguler() {
        super("Reguler", 10000, 0);
    }

    @Override
    int hitungBiaya(int berat) throws Exception {
        cekBerat(berat);
        return berat * tarif;
    }
}
class Express extends Pengiriman {
    static final int TAMBAHAN_EXPRESS = 5000;

    Express() {
        super("Express", 20000, TAMBAHAN_EXPRESS);
    }

    @Override
    int hitungBiaya(int berat) throws Exception {
        cekBerat(berat);
        return berat * tarif + TAMBAHAN_EXPRESS;
    }
}

class ExpressPremium extends Express {
    static final int TAMBAHAN_PREMIUM = 10000;

    ExpressPremium() {
        namaLayanan = "Express Premium";
        tambahan += TAMBAHAN_PREMIUM;
    }

    @Override
    int hitungBiaya(int berat) throws Exception {
        return super.hitungBiaya(berat) + TAMBAHAN_PREMIUM;
    }
}
