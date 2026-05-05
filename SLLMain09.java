import java.util.Scanner;

public class SLLMain09 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SingleLinkedList09 sll = new SingleLinkedList09();

        System.out.print("Masukkan jumlah data: ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < n; i++) {
            System.out.println("\nData ke-" + (i + 1));

        System.out.print("NIM   : ");
        String nim = sc.nextLine();
        System.out.print("Nama  : ");
        String nama = sc.nextLine();
        System.out.print("Kelas : ");
        String kelas = sc.nextLine();
        System.out.print("IPK   : ");
        double ipk = sc.nextDouble();
        sc.nextLine();

        Mahasiswa09 mhs = new Mahasiswa09(nim, nama, kelas, ipk);

        sll.addLast(mhs);
        sll.print();
        }
        // Modifikasi Praktikum 2
        System.out.println("\nIndex NIM 001: " + sll.indexOf("001"));
        System.out.println("\nData pada index ke-1:");
        Mahasiswa09 data = sll.getData(1);
        if (data != null) {
            data.tampilInformasi();
        } else {
            System.out.println("Data tidak ditemukan");
        }
        System.out.println("\nSetelah removeFirst:");
        sll.removeFirst();
        sll.print();

        System.out.println("\nSetelah removeLast:");
        sll.removeLast();
        sll.print();
    }
}