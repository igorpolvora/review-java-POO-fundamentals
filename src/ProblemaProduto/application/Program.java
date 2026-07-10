package ProblemaProduto.application;

import java.util.Scanner;
import java.util.Locale;

import ProblemaProduto.entities.Product;

public class Program {
    public static void main(String[] args) {
        
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        Product product = new Product();

        System.out.println("Enter product data:");
        System.out.print("Name: ");
        product.name = sc.nextLine();
        System.out.print("Price: ");
        product.price = sc.nextDouble();
        System.out.print("Quantity: ");
        product.quantity = sc.nextInt();

        System.out.println("Product data: " + product.name + ", $" + String.format("%.2f", product.price) + ", " + product.quantity + " units, Total: $" + String.format("%.2f", product.totalValueInStock()));
        System.out.println();
        System.out.print("Enter the number of products to be added in stock: ");
        int quantityToAdd = sc.nextInt();
        product.addProducts(quantityToAdd);
        System.out.println("Updated data: " + product.name + ", $" + String.format("%.2f", product.price) + ", " + product.quantity + " units, Total: $" + String.format("%.2f", product.totalValueInStock()));
        System.out.println();

        System.out.print("Enter the number of products to be removed from stock: ");
        int quantityToRemove = sc.nextInt();
        product.removeProducts(quantityToRemove);
        System.out.println("Updated data: " + product.name + ", $" + String.format("%.2f", product.price) + ", " + product.quantity + " units, Total: $" + String.format("%.2f", product.totalValueInStock()));
        
        sc.close();
    }
}
