public class Main {
    public static void main(String[] args) {
        SalariedEmployee salaried = new SalariedEmployee("plontos", 50000);
        System.out.println("Nama pegawai: " + salaried.getName());
        System.out.println("Gaji pegawai: " + salaried.earning());
    }
}
