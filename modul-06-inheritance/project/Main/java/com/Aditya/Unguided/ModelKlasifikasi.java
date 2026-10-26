class ModelKlasifikasi extends ModelUmum {
    private int jumlahKelas;

    // Constructor menggunakan super untuk kelas induk
    public ModelKlasifikasi(String namaModel, int jumlahDataLatih, int jumlahKelas) {
        super(namaModel, jumlahDataLatih);
        this.jumlahKelas = jumlahKelas;
    }

    public int getJumlahKelas() {
        return jumlahKelas;
    }

    // Override method tampilkanInformasi
    @Override
    public void tampilkanInformasi() {
        super.tampilkanInformasi();
        System.out.println("Jumlah kelas: " + jumlahKelas);
    }

    // Override method hitungBiaya tanpa parameter
    @Override
    public int hitungBiaya() {
        return super.hitungBiaya() * jumlahKelas;
    }
}