//Problem Statement 1

public class IncomeTax {

    public static void main(String[] args) {

        double income = 1400000;

        double baseTax = 0;
        double cess;
        double totalTax;
        double netIncome;

        if (income > 1200000) {
            baseTax += (income - 1200000) * 0.15;
            baseTax += 500000 * 0.10;
            baseTax += 400000 * 0.05;
        }

        else if (income > 700000) {
            baseTax += (income - 700000) * 0.10;
            baseTax += 400000 * 0.05;
        }

        else if (income > 300000) {
            baseTax += (income - 300000) * 0.05;
        }

        cess = baseTax * 0.04;

        totalTax = baseTax + cess;

        netIncome = income - totalTax;

        System.out.printf("Base Tax: Rs %.2f%n", baseTax);
        System.out.printf("Cess (4%%): Rs %.2f%n", cess);
        System.out.printf("Total Tax: Rs %.2f%n", totalTax);
        System.out.printf("Net Take-Home: Rs %.2f%n", netIncome);
    }
}
