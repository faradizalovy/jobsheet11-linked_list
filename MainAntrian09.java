import java.util.Scanner;

public class MainAntrian09 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        QueueAntrian09 queue = new QueueAntrian09();

        int pilih;
        do {
            System.out.println("\n=== ANTRIAN LAYANAN KEMAHASISWAAN ===");
            System.out.println("1. Tambah Antrian");
            System.out.println("2. Panggil Antrian");
            System.out.println("3. Cek Antrian Terdepan");
            System.out.println("4. Cek Antrian Terakhir");
            System.out.println("5. Tampilkan Semua Antrian");
            System.out.println("6. Jumlah Antrian");
            System.out.println("7. Kosongkan Antrian");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");
            pilih = sc.nextInt();
            sc.nextLine();

            switch (pilih) {
                case 1:
                    System.out.print("NIM        : ");
                    String nim = sc.nextLine();
                    System.out.print("Nama       : ");
                    String nama = sc.nextLine();
                    System.out.print("Keperluan  : ");
                    String keperluan = sc.nextLine();

                    MahasiswaAntrian09 mhs = new MahasiswaAntrian09(nim, nama, keperluan);
                    queue.enqueue(mhs);
                    break;
                case 2:
                    queue.dequeue();
                    break;
                case 3:
                    queue.peekFront();
                    break;
                case 4:
                    queue.peekRear();
                    break;
                case 5:
                    queue.print();
                    break;
                case 6:
                    queue.jumlah();
                    break;
                case 7:
                    queue.clear();
                    break;
                case 0:
                    System.out.println("Terima kasih.");
                    break;
                default:
                    System.out.println("Menu tidak valid!");
            }

        } while (pilih != 0);
    }
}