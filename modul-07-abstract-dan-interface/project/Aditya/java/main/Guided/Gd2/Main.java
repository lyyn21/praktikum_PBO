public class Main {
    public static void main(String[] args) {
        Payable[] items = new Payable[2];
        items[0] = new Invoice("monitor", 2, 1500000.0);
        items[1] = new SalariedEmployee("John Doe", 5000000.0);

        // Dynsmic dispatch : java otomatis mengeksekusi rumus yang sesuai dengan tipe objek yang sedang diacu
        for (Payable item : items) {
            System.out.println("jumlah yang perlu dibayar: Rp " + item.getPaymentAmount());
        }
    }
}
