public class Effective extends Collaborator {
    public PositionLevel level;

    public Effective(String name, PositionLevel level) {
        super(name);
        this.level = level;

        calculateGrossSalary();
    }

    @Override
    public void calculateGrossSalary() {
        double minimumSalary = 1518.00;

        if (this.level == PositionLevel.Junior) {
            this.setSalary(minimumSalary);
        } else if (this.level == PositionLevel.Pleno) {
            this.setSalary(minimumSalary * 2);
        } else if (this.level == PositionLevel.Senior) {
            this.setSalary(minimumSalary * 5);
        }
    }
}
