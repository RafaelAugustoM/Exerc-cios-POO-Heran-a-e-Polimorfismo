package application;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

import entities.ImportedProduct;
import entities.Product;
import entities.UsedProduct;

public class Program1 {

	public static void main(String[] args) {
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		List<Product> products = new ArrayList<>(); 
		
		System.out.print("Enter the number of products: ");
		int n = sc.nextInt();
		for (int i = 0; i < n; i++) {
			System.out.println("Product #" + (i + 1) + " data:");
			System.out.print("Common, used or imported (c/u/i)? ");
			char type = Character.toUpperCase(sc.next().charAt(0));
			sc.nextLine();
			System.out.print("Name: ");
			String name = sc.nextLine();
			System.out.print("Price: ");
			Double price = sc.nextDouble();
			if (type == 'C') {
				products.add(new Product(name, price));
			}
			else if (type == 'U') {
				System.out.print("Manufacture date (DD/MM/YYYY):");
				LocalDate manufactureDate = LocalDate.parse(sc.next(), formatter);
				products.add(new UsedProduct(name, price, manufactureDate));	
			}
			else {
				System.out.print("Customs fee: ");
				double customsFee = sc.nextDouble();
				products.add(new ImportedProduct(name, price, customsFee));	
			}
		}
		System.out.println();
		System.out.println("PRICE TAGS:");
		for (Product i : products) {
				System.out.println(i.priceTag());
			}
		sc.close();
		}
	}
