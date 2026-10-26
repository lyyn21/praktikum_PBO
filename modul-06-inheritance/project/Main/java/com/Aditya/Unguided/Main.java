public class Main {
    public static void main(String[] args) {
        // Membuat tiga objek dengan tipe referensi kelas induk (Polimorfisme)
        ModelUmum regresi = new ModelRegresi("Regresi Linier", 500, 4);
        ModelUmum klasifikasi = new ModelKlasifikasi("Decision Tree", 800, 3);
        ModelUmum deepLearning = new ModelDeepLearning("Neural Network", 1000, 5, 3);

        // Menyimpan ketiga objek dalam satu array bertipe kelas induk
        ModelUmum[] daftarModel = {regresi, klasifikasi, deepLearning};

        int totalBiaya = 0;

        // Perulangan untuk setiap elemen array
        for (ModelUmum model : daftarModel) {
            model.tampilkanInformasi();
            int biaya = model.hitungBiaya();
            System.out.println("Biaya komputasi: " + biaya);
            totalBiaya += biaya;
            System.out.println(); // Baris kosong pemisah
        }

        // Menampilkan total biaya keseluruhan
        System.out.println("Total biaya: " + totalBiaya + ".");

        // Menampilkan biaya khusus sesuai permintaan soal
        System.out.println("Biaya 10 epoch (Neural Network): " + daftarModel[2].hitungBiaya(10));
        System.out.println("Biaya 10 epoch (Regresi Linier): " + daftarModel[0].hitungBiaya(10));
        
        // Melakukan casting ke ModelRegresi untuk mengakses method hitungBiaya dengan 2 parameter (epoch & batch)
        System.out.println("Biaya 10 epoch batch 50 (Regresi Linier): " + ((ModelRegresi) daftarModel[0]).hitungBiaya(10, 50));
    }
}