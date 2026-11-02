public class Main {
    public static void main(String[] args) {
        Payable.logTransaction("sistem pembayaran diinisiasikan...");

        Payable[] items = new Payable[2];
        items[0] = new Invoice("Ram DDR 5 16 GB", 2, 200000);
        items[1] = new SalariedEmployee("John Doe", 10000);

        for (Payable item : items) {
            item.printReceipt();
        }

        Payable.logTransaction("Transaksi selesai diproses...");
    }


}
