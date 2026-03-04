package application;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

import entities.Company;
import entities.Individual;
import entities.TaxPayer;

public class Program {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		List<TaxPayer> list = new ArrayList<>();

		System.out.print("Enter the number of tax payers: ");
		int N = sc.nextInt();

		for (int i = 0; i < N; i++) {
			System.out.print("Individual or Company (i/C)?: ");
			char resp = sc.next().charAt(0);

			sc.nextLine();

			if (resp == 'i') {
				System.out.print("Name: ");
				String name = sc.nextLine();

				System.out.print("Anual Income: ");
				double anualIncome = sc.nextDouble();

				System.out.print("Health expenditures: ");
				double healthExpenditures = sc.nextDouble();

				TaxPayer tax = new Individual(name, anualIncome, healthExpenditures);
				list.add(tax);
			} else

			if (resp == 'c') {
				System.out.print("Name: ");
				String name = sc.nextLine();

				System.out.print("Anual Income: ");
				double anualIncome = sc.nextDouble();

				System.out.print("Number of employees: ");
				int numberOfEmployers = sc.nextInt();

				TaxPayer tax = new Company(name, anualIncome, numberOfEmployers);
				list.add(tax);
			}

		}

		System.out.println();

		System.out.println("---Taxes Paid---");
		for (TaxPayer tax : list) {
			System.out.println(tax.getName() + ":" + " $" + String.format("%.2f", tax.tax()));
		}

		double soma = 0;
		
		for (TaxPayer tax : list) {
			soma += tax.tax();
		}
		
		System.out.println("Total Taxes: $" + String.format("%.2f", soma));
		
		sc.close();
	}

}
