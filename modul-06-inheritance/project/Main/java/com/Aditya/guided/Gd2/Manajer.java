public class Manajer extends Employee {
    private String alamat;

    public Manajer(String name, String alamat) {
        super(name);
        this.alamat = alamat;
    }
    
    public void tampilinformasi() {
        super.tampilnama();
        System.out.println("Alamat: " + alamat);
        System.out.println("Department: " + super.department);
    }
}
