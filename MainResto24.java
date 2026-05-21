import java.util.Scanner;

public class MainResto24 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        DoubleLinkedList24 antrian = new DoubleLinkedList24();
        DoubleLinkedList24 pesanan = new DoubleLinkedList24();

        int pilih;

        do {

            System.out.println("\n==============================");
            System.out.println(" SISTEM ANTRIAN ROYAL DELISH ");
            System.out.println("==============================");
            System.out.println("1. Tambah Antrian");
            System.out.println("2. Cetak Antrian");
            System.out.println("3. Hapus Antrian dan Pesan");
            System.out.println("4. Laporan Pesanan");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu : ");
            pilih = sc.nextInt();
            sc.nextLine();

            switch (pilih) {

                case 1:

                    System.out.print("Nama Pembeli : ");
                    String nama = sc.nextLine();

                    System.out.print("No HP : ");
                    String hp = sc.nextLine();

                    antrian.tambahAntrian(nama, hp);
                    break;

                case 2:

                    antrian.tampilAntrian();
                    break;

                case 3:

                    pembeli24 pembeli = antrian.hapusAntrian();

                    if (pembeli != null) {

                        System.out.println("\nPembeli dipanggil:");
                        System.out.println("Nama : " + pembeli.namaPembeli);

                        System.out.print("Kode Pesanan : ");
                        int kode = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Nama Pesanan : ");
                        String namaPesanan = sc.nextLine();

                        System.out.print("Harga : ");
                        int harga = sc.nextInt();

                        pesanan.tambahPesanan(
                                kode,
                                namaPesanan,
                                harga
                        );

                        System.out.println(
                                pembeli.namaPembeli
                                + " memesan "
                                + namaPesanan
                        );
                    }

                    break;

                case 4:

                    pesanan.tampilPesanan();
                    break;

                case 0:

                    System.out.println("Program selesai");
                    break;

                default:

                    System.out.println("Menu tidak tersedia!");
            }

        } while (pilih != 0);

        sc.close();
    }
}