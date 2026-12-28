public class Doctor extends Person {
    private String specialization;
    private double salary;

    public Doctor() {
        super();
        this.specialization= "Not assigned";
        this.salary = 0.0;
    }

    public Doctor(String name, int age, String specialization, double salary) {
        super(name, age);
        this.specialization= isValidText(specialization) ? specialization.trim() : "Not assigned";
        this.salary= isValidSalary(salary) ? salary : 0.0;
    }

    private boolean isValidText(String text) {
        return text!= null && !text.isBlank();
    }

    private boolean isValidSalary(double salary) {
        return Double.isFinite(salary) && salary>= 0.0;
    }

    public String getSpecialization() {
        return specialization;
    }

    public double getSalary() {
        return salary;
    }

    public void setSpecialization(String specialization) {
        if (isValidText(specialization)) {
            this.specialization= specialization.trim();
        }
    }

    public void setSalary(double salary) {
        if (isValidSalary(salary)) {
            this.salary= salary;
        }
    }

    @Override
    public void displayInfo() {
        System.out.println(toString());
    }

    @Override
    public String toString() {
        return "Doctor [" + id + "] | Name: " + getName() + " | Age: " + getAge()
                + " | Specialization: " + specialization + " | Salary: " + salary;
    }
}
