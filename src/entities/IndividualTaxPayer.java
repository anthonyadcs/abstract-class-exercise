package entities;

public class IndividualTaxPayer extends TaxPayer {
    private Double healthIncome;

    public IndividualTaxPayer() {
        super();
    }

    public IndividualTaxPayer(String name, Double anualIncome, Double healthIncome) {
        super(name, anualIncome);
        this.healthIncome = healthIncome;
    }

    @Override
    public void calculateTax() {
        double tax = 0.00;

        if (super.getAnualIncome() < 20000) {
            tax += super.getAnualIncome() * 0.15;
        } else {
            tax += super.getAnualIncome() * 0.25;
        }

        if (healthIncome > 0) {
            tax -= (healthIncome * 0.5);
        }

        super.setTax(tax);
    }

    public Double getHealthIncome() {
        return healthIncome;
    }

    public void setHealthIncome(Double healthIncome) {
        this.healthIncome = healthIncome;
    }
}
