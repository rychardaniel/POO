public class Provider extends Collaborator {
    public double hoursWorked;
    public double hourlyRate;

    public Provider(String name, double hoursWorked, double hourlyRate) {
        super(name);

        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;

        calculateGrossSalary();
    }

    @Override
    public void calculateGrossSalary() {
        double salary = this.hoursWorked * this.hourlyRate;
        this.setSalary(salary);
    }
}
