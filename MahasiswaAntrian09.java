public class MahasiswaAntrian09 {
    String nim;
    String nama;
    String keperluan;

    public MahasiswaAntrian09(String nim, String nama, String keperluan) {
        this.nim = nim;
        this.nama = nama;
        this.keperluan = keperluan;
    }

    public void tampil() {
        System.out.println("NIM: " + nim + " | Nama: " + nama + " | Keperluan: " + keperluan);
    }
}