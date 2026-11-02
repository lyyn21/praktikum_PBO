//bentuk konkret: perannya jelas sebagai pegawai dengan skema gaji tetap
public class SalariedEmployee extends Employee {
    private double weeklySalary;

    public SalariedEmployee(String name, double weeklySalary) {
        super(name);
        this.weeklySalary = weeklySalary;
    }

    @Override
    public double earning() {
        return weeklySalary;
    }
}
