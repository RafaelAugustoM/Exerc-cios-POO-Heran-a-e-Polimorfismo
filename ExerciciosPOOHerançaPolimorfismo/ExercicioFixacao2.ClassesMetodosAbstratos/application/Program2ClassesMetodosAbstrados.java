package application;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

import entities.Contribuinte;
import entities.PessoaFísica;
import entities.PessoaJurídica;

public class Program2ClassesMetodosAbstrados {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		List<Contribuinte> contribuintes = new ArrayList<>();
		
		System.out.print("Enter the number of tax payers: ");
		int n = sc.nextInt();
		
		for (int i = 1; i<=n; i++) {
			System.out.println("Tax payer #" + i + " data:");
			System.out.print("Individual or company (i/c)? ");
			char tipo = Character.toUpperCase(sc.next().charAt(0));
			sc.nextLine();
			System.out.print("Name: ");
			String name = sc.nextLine();
			System.out.print("Anual income: ");
			double rendaAnual = sc.nextDouble();
			if (tipo == 'I') {
				System.out.print("Health expenditures: ");
				double gastosSaude = sc.nextDouble();
				contribuintes.add(new PessoaFísica(name, rendaAnual, gastosSaude));
			}
			else {
				System.out.print("Number of employees: ");
				int numeroFunc = sc.nextInt();
				contribuintes.add(new PessoaJurídica(name, rendaAnual, numeroFunc));
			}
		}
			
			System.out.println();
			System.out.println("TAXES PAID:");
			for (Contribuinte c : contribuintes) {
				System.out.println(c.getName() + ": $ " + String.format("%.2f", c.impostoPg()));
			}
			
			double soma = 0.0;
			for (Contribuinte c : contribuintes) {
				soma += c.impostoPg();
			}
			
			System.out.println();
			System.out.println("TOTAL TAXES: $" + String.format("%.2f", soma));
		
		sc.close();
	}
}
