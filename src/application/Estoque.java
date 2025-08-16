package application;

import entities.Product;

import java.util.Locale;
import java.util.Scanner;

public class Estoque {

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        Product product = new Product();
        System.out.println("Entre com dados de um produto: ");
        System.out.print("Nome: ");
        product.name = sc.nextLine();
        System.out.print("Price: ");
        product.price = sc.nextDouble();
        System.out.print("Quantidade em estoque: ");
        product.quantity = sc.nextInt();

        System.out.println("Informações do Produto  " + product);

        System.out.println();
        System.out.print("Entre com o número de produtos no estoque: ");
        int quantity = sc.nextInt();
        product.addProducts(quantity);

        System.out.println("Estoque Atual " + product);

        System.out.println();
        System.out.print("Entre com o número de produtos vendidos: ");
        quantity = sc.nextInt();
        product.removeProducts(quantity);

        System.out.println("Estoque Atual " + product);

        sc.close();

    }

}
