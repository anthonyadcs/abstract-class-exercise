import entities.IndividualTaxPayer;
import entities.LegalEntityTaxPayer;
import entities.TaxPayer;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of tax payers: ");

        List<TaxPayer> taxPayers = new ArrayList<>();

        int numberOfTaxPayers = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < numberOfTaxPayers; i++) {
            TaxPayer taxPayer;

            System.out.printf("Tax payer %d data:", i + 1);
            System.out.println();

            System.out.print("Individual or company? (i/c): ");
            char typeOfTaxPayer = sc.nextLine().toLowerCase().charAt(0);

            System.out.print("Name: ");
            String name = sc.nextLine();

            System.out.print("Anual income: ");
            double anualIncome = sc.nextDouble();
            sc.nextLine();

            if(typeOfTaxPayer == 'i'){
                System.out.print("Health expenditures: ");
                double healthExpenditures = sc.nextDouble();
                sc.nextLine();

                taxPayer = new IndividualTaxPayer(name, anualIncome, healthExpenditures);
            } else {
                System.out.print("Number of employees: ");
                int numberOfEmployees = sc.nextInt();
                sc.nextLine();

                taxPayer = new LegalEntityTaxPayer(name, anualIncome, numberOfEmployees);
            }

            taxPayers.add(taxPayer);
        }
        System.out.println();

        double totalPaid = 0.00;
        System.out.println("TAXES PAID: ");
        for(TaxPayer taxPayer : taxPayers){
            taxPayer.calculateTax();

            System.out.printf("%s: $ %.2f%n", taxPayer.getName(), taxPayer.getTax());

            totalPaid += taxPayer.getTax();
        }

        System.out.println();
        System.out.println("Total paid: " + totalPaid);

        sc.close();
    }
}