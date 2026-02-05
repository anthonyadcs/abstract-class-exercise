package entities;

public class LegalEntityTaxPayer extends TaxPayer{
    private Integer numberOfEmployees;

    public LegalEntityTaxPayer() {
        super();
    }

    public LegalEntityTaxPayer(String name, Double anualIncome, Integer numberOfEmployees) {
        super(name, anualIncome);
        this.numberOfEmployees = numberOfEmployees;
    }

    @Override
    public void calculateTax() {
        double tax = 0.00;

        if (numberOfEmployees > 10) {
            tax += super.getAnualIncome() * 0.14;
        } else {
            tax += super.getAnualIncome() * 0.16;
        }

        super.setTax(tax);
    }

    public Integer getNumberOfEmployees() {
        return numberOfEmployees;
    }

    public void setNumberOfEmployees(Integer numberOfEmployees) {
        this.numberOfEmployees = numberOfEmployees;
    }
}
