class ModelDeepLearning extends ModelKlasifikasi {
    private int jumlahLayer;

    // Constructor menggunakan super untuk kelas di atasnya (ModelKlasifikasi)
    public ModelDeepLearning(String namaModel, int jumlahDataLatih, int jumlahKelas, int jumlahLayer) {
        super(namaModel, jumlahDataLatih, jumlahKelas);
        this.jumlahLayer = jumlahLayer;
    }

    public int getJumlahLayer() {
        return jumlahLayer;
    }

    // Override method tampilkanInformasi dari kelas di atasnya
    @Override
    public void tampilkanInformasi() {
        super.tampilkanInformasi();
        System.out.println("Jumlah layer: " + jumlahLayer);
    }

    // Override method hitungBiaya tanpa parameter
    @Override
    public int hitungBiaya() {
        return super.hitungBiaya() + (jumlahLayer * 200);
    }
}