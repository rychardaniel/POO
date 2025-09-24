public abstract class Collaborator {
    public String name;
    public double grossSalary;

    public Collaborator(String name) {
        this.name = name;
    }

    protected void setSalary(double salary) {
        this.grossSalary = salary;
    }

    public abstract void calculateGrossSalary();

    public double getNetSalary() {
        try {
            double pension = pension(grossSalary);
            double salaryAfterPension = grossSalary - pension;
            double incomeTax = incomeTax(salaryAfterPension);
            return grossSalary - (pension + incomeTax) ;
        } catch(Exception e) {
            System.out.println(e.getMessage());
            return 0.0;
        }

    }

    public void folderPrint() {
        double pension;
        double salaryAfterPension;
        double incomeTax;
        double netSalary;

        try {
            pension = pension(grossSalary);
            salaryAfterPension = grossSalary - pension;
            incomeTax = incomeTax(salaryAfterPension);
            netSalary = grossSalary - (pension + incomeTax);
        } catch(Exception e) {
            System.out.println(e.getMessage());
            return;
        }
        

        System.out.println("Name: " + name);
        System.out.printf("Gross Salary: %.2f%n", grossSalary);
        System.out.printf("Net Salary: %.2f%n", netSalary);
        System.out.printf("Pension: %.2f%n", pension);
        System.out.printf("Income Tax: %.2f%n", incomeTax);
    }

    private double pension(double value) throws Exception {
        if (this.grossSalary == 0.0)
            throw new Exception("Gross salary cannot be zero for pension calculation");

        if (value < 1518) {
            return value * 0.075 ;
        } else if (value < 2793.88) {
            return (value * 0.09) - 22.77 ;
        } else if (value < 4190.83) {
            return (value * 0.12) - 106.59 ;
        } else if (value <= 8157.41) {
            return (value * 0.14) - 190.40 ;
        } else {
            return (8157.41 * 0.14) - 190.40 ;
        }
    }

    private double incomeTax(double value) throws Exception {
        if (this.grossSalary == 0.0)
            throw new Exception("Gross salary cannot be zero for income tax calculation");

        if (value < 2259.20) {
            return 0.0;
        } else if (value < 2793.88) {
            return (value * 0.075) - 182.16 ;
        } else if (value < 3751.05) {
            return (value * 0.15) - 394.16 ;
        } else if (value <= 4664.68) {
            return (value * 0.225) - 675.49 ;
        } else {
            return (value * 0.275) - 908.73 ;
        }
    }
}
