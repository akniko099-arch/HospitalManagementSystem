public class Patient extends Person implements Billable {
    private String diagnosis;
    private double outstandingBalance;

    public Patient() {
        super();
        this.diagnosis= "Not assigned";
        this.outstandingBalance= 0.0;
    }

    public Patient(String name, int age, String diagnosis, double outstandingBalance) {
        super(name, age);
        this.diagnosis= isValidText(diagnosis) ? diagnosis.trim() : "Not assigned";
        this.outstandingBalance= isValidMoney(outstandingBalance) ? outstandingBalance : 0.0;
    }

    private boolean isValidText(String text) {
        return text!=null && !text.isBlank();
    }

    private boolean isValidMoney(double value) {
        return Double.isFinite(value) && value >=0.0;
    }

    private boolean isValidPositiveAmount(double amount) {
        return Double.isFinite(amount)&&amount > 0.0;
    }

    public String getDiagnosis() {
        return diagnosis;
    }

    public double getOutstandingBalance() {
        return outstandingBalance;
    }

    public void setDiagnosis(String diagnosis) {
        if (isValidText(diagnosis)) {
            this.diagnosis=diagnosis.trim();
        }
    }

    @Override
    public boolean addCharge(double amount) {
        if (!isValidPositiveAmount(amount)) {
            return false;
        }
        double updated=this.outstandingBalance + amount;
        if (!Double.isFinite(updated)) {
            return false;
        }
        this.outstandingBalance=updated;
        return true;
    }

    @Override
    public boolean payBill(double amount) {
        if (!isValidPositiveAmount(amount) || amount > this.outstandingBalance) {
            return false;
        }
        this.outstandingBalance -=amount;
        return true;
    }

    @Override
    public void displayInfo() {
        System.out.println(toString());
    }

    @Override
    public String toString() {
        return "Patient [" + id + "] | Name: " + getName() + " | Age: " + getAge()
                + " | Diagnosis: " + diagnosis + " | Balance: " + outstandingBalance;
    }
}
