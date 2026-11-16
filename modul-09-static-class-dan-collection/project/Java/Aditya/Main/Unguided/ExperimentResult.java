public class ExperimentResult implements Comparable<ExperimentResult> {
    // Static variable: menghitung jumlah eksperimen yang sudah dibuat
    private static int jumlahEksperimen = 0;

    private String namaModel;
    private double akurasi;
    private int waktuTraining;

    public ExperimentResult(String namaModel, double akurasi, int waktuTraining) {
        this.namaModel = namaModel;
        this.akurasi = akurasi;
        this.waktuTraining = waktuTraining;
        jumlahEksperimen++;
    }

    // Static method: mengambil jumlah eksperimen
    public static int getJumlahEksperimen() {
        return jumlahEksperimen;
    }

    public String getNamaModel() {
        return namaModel;
    }

    public double getAkurasi() {
        return akurasi;
    }

    public int getWaktuTraining() {
        return waktuTraining;
    }

    // Urutan default: akurasi tertinggi ke terendah
    @Override
    public int compareTo(ExperimentResult other) {
        return Double.compare(other.akurasi, this.akurasi);
    }

    @Override
    public String toString() {
        return "Model=" + namaModel + ", akurasi=" + akurasi + ", waktu=" + waktuTraining + " detik";
    }
}