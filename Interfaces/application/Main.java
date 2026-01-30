package application;

import java.util.Scanner;

import model.CarRental;
import model.Vehicle;
import service.BrazilTaxService;
import service.RentalService;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Main {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

        System.out.println("Modelo do carro?");
        String model = scn.nextLine();
        System.out.println("Retirada");
        LocalDateTime start = LocalDateTime.parse(scn.nextLine(), fmt);
        System.out.println("Retorno");
        LocalDateTime finish = LocalDateTime.parse(scn.nextLine(), fmt);

        CarRental car = new CarRental(start, finish, new Vehicle(model));

        System.out.print("Entre com o preço por hora");
        double pricePerHour = scn.nextDouble();
        System.out.print("Entre com o preço por dia");
        double pricePerDay = scn.nextDouble();

        RentalService rentalService = new RentalService(pricePerHour, pricePerDay, new BrazilTaxService());

        rentalService.processInvoice(car);

        System.out.println("Fatura: ");
        System.out.println("Pagamento básico: "+ car.getInvoices().getBasicPayment());
        System.out.println("Imposto: "+ car.getInvoices().getTax());
        System.out.println("Pagamento total: "+ car.getInvoices().getTotalPayment());

        scn.close();


    }
}
