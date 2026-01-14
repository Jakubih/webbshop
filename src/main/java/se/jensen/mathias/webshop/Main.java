package se.jensen.mathias.webshop;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;



public class Main {

    private static List<Product> products  = new ArrayList<>();

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            //menyn visas
            System.out.println("\n*** Webshop Admin ***");
            System.out.println("1. Lägg till en produkt");
            System.out.println("2. Lista alla produkter");
            System.out.println("3. Visa info om en produkt");
            System.out.println("4. Avsluta applikationen");
            System.out.print("Välj ett alternativ");

            int choice = scanner.nextInt();
            scanner.nextLine(); //rensar buffern

            switch (choice) {
                case 1:
                    addProduct(scanner);
                    break;

                case 2:
                    listProducts();
                    break;

                case 3:
                    showProduct(scanner);
                    break;

                case 4:
                    running = false;
                    System.out.println("Applikationen avslutas");
                    break;

                default:
                    System.out.println("Ogiltigt val.");
            }
        }
        scanner.close();

    }

    //metod for att lagga till en produkt
    private static void addProduct(Scanner scanner) {

        System.out.println("Välj typ av vara");
        System.out.println("1. Spel");
        System.out.println("2. Elektronik");
        System.out.println("3. Bok");

        int type  = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Artikelnummer: ");
        String articleNumber  = scanner.nextLine();

        System.out.println("Titel: ");
        String title  = scanner.nextLine();

        //gor sa att kunden kan skriva in kr i priset, sa att programmet inte kraschar
        double price = 0;
        boolean validPrice = false;

        while(!validPrice) {
            System.out.println("Pris (exempelvis 100kr)");
            String priceInput = scanner.nextLine();

            try {
                priceInput = priceInput
                        .replace("kr", "")
                        .replace("KR", "")
                        .trim();

                price = Double.parseDouble(priceInput);

                if (price <= 0){
                    System.out.println("Priset måste vara större än 0");
                } else {
                    validPrice = true;
                }
            } catch (NumberFormatException e){
                    System.out.println("Felaktigt pris, försök igen");
                }
        }


        System.out.println("Beskrivning: ");
        String description  = scanner.nextLine();

        Product product = null;

        //skapar ratt objekt baserat pa val
        if (type == 1) {
            product = new Game(articleNumber, title, price, description);
        } else if (type == 2) {
            product = new Electronics(articleNumber, title, price, description);
        } else if (type == 3) {
            product = new Book(articleNumber, title, price, description);
        } else {
            System.out.println("Ogiltig typ av vara");
            return;
        }

        products.add(product);
        System.out.println("Varan har lagts till!");

    }

    //metoden for att lista produkterna
    private static void listProducts() {
        if (products.isEmpty()) {
            System.out.println("Inga varor finns i listan");
            return;
        }

        for (Product product : products) {
            System.out.println("************");
            System.out.println(product.getInfo());
        }
    }
    //metoden for att visa info angaende en specifik produkt
    private static void showProduct(Scanner scanner) {

        System.out.print("Ange artikelnummer: ");
        String articleNumber = scanner.nextLine();

        for (Product product : products) {
            if (product.getArticleNumber().equals(articleNumber)) {
                System.out.println(product.getInfo());
                return;
            }
        }

        System.out.println("Ingen vara hittades");

    }

}
