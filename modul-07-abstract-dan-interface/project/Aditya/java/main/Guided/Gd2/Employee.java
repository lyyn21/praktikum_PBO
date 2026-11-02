public abstract class Employee implements Payable {
    private String name;

    public Employee(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    //setiap pegawai pasti punya gaji tapi rumusnya berbeda-beda, maka method earning() dibuat abstract
    public abstract double earning();

    // saat ada penagihan, alihkan langsung metode kalkulasi gaji (earning)
    @Override 
    public double getPaymentAmount() {
        return earning();
    }

}
