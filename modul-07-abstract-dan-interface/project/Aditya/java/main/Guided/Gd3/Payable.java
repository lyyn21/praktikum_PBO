public interface Payable {
    double getPaymentAmount();

    //fitur baru
    default void printReceipt() {
        System.out.println("Struk Resmi - total: Rp " + getPaymentAmount());
    }

    //fungsi statis
    static void logTransaction(String message) {
        System.out.println("[Audit Log] " + message);
    }

}
