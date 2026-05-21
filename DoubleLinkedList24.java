public class DoubleLinkedList24 {
    node24 head;
    node24 tail;
    int nomorAntrian = 1;

    public boolean isEmptyPembeli() {
        return head == null;
    }

    public void tambahAntrian(String nama, String hp) {

        pembeli24 pembeli = new pembeli24(nomorAntrian++, nama, hp);

        node24 baru = new node24(null, pembeli, null);

        if (isEmptyPembeli()) {
            head = tail = baru;
        } else {
            tail.next = baru;
            baru.prev = tail;
            tail = baru;
        }

        System.out.println("Antrian berhasil ditambahkan dengan nomor : " + pembeli.noAntrian);
    }

    public void tampilAntrian() {

        if (isEmptyPembeli()) {
            System.out.println("Antrian kosong!");
            return;
        }

        System.out.println("\n===== DAFTAR ANTRIAN =====");
        System.out.println("No\tNama\t\tNo HP");

        node24 temp = head;

        while (temp != null) {

            pembeli24 p = (pembeli24) temp.data;

            System.out.println(
                    p.noAntrian + "\t"
                    + p.namaPembeli + "\t\t"
                    + p.noHp
            );

            temp = temp.next;
        }
    }

    public pembeli24 hapusAntrian() {

        if (isEmptyPembeli()) {
            System.out.println("Antrian kosong!");
            return null;
        }

        pembeli24 hapus = (pembeli24) head.data;

        if (head == tail) {
            head = tail = null;
        } else {
            head = head.next;
            head.prev = null;
        }

        return hapus;
    }

    public void tambahPesanan(int kode, String nama, int harga) {

        pesanan24 pesanan = new pesanan24(kode, nama, harga);

        node24 baru = new node24(null, pesanan, null);

        if (head == null) {
            head = tail = baru;
        } else {
            tail.next = baru;
            baru.prev = tail;
            tail = baru;
        }
    }

    public void sortingPesanan() {

        if (head == null) {
            return;
        }

        for (node24 i = head; i.next != null; i = i.next) {

            for (node24 j = head; j.next != null; j = j.next) {

                pesanan24 p1 = (pesanan24) j.data;
                pesanan24 p2 = (pesanan24) j.next.data;

                if (p1.namaPesanan.compareToIgnoreCase(
                        p2.namaPesanan) > 0) {

                    Object temp = j.data;
                    j.data = j.next.data;
                    j.next.data = temp;
                }
            }
        }
    }

    public void tampilPesanan() {

        if (head == null) {
            System.out.println("Belum ada pesanan!");
            return;
        }

        sortingPesanan();

        System.out.println("\n===== LAPORAN PESANAN =====");
        System.out.println("Kode\tNama Pesanan\tHarga");

        node24 temp = head;

        int total = 0;

        while (temp != null) {

            pesanan24 p = (pesanan24) temp.data;

            System.out.println(
                    p.kodePesanan + "\t"
                    + p.namaPesanan + "\t\t"
                    + p.harga
            );

            total += p.harga;

            temp = temp.next;
        }

        System.out.println("----------------------------");
        System.out.println("Total Pendapatan : " + total);
    }
}