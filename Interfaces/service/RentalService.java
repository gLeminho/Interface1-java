package service;

import model.Invoices;

import java.time.Duration;

import model.CarRental;

public class RentalService {
    private double pricePerHour;
    private double pricePerDay;

    private TaxService taxService;

    public RentalService(double pricePerHour, double pricePerDay, TaxService taxService) {
        this.pricePerHour = pricePerHour;
        this.pricePerDay = pricePerDay;
        this.taxService = taxService;
    }

    public double getPricePerHour() {
        return pricePerHour;
    }

    public void setPricePerHour(double pricePerHour) {
        this.pricePerHour = pricePerHour;
    }

    public double getPricePerDay() {
        return pricePerDay;
    }

    public void setPricePerDay(double pricePerDay) {
        this.pricePerDay = pricePerDay;
    }

    public TaxService getTaxService() {
        return taxService;
    }

    public void setTaxService(TaxService taxService) {
        this.taxService = taxService;
    }

    public void processInvoice(CarRental cr){
        double minutes = Duration.between(cr.getStart(), cr.getFinish()).toMinutes();
        double hours = minutes / 60;

        double basicPayment;
        if(hours <= 12){
           basicPayment = pricePerHour * Math.ceil(hours);
        }else{

            basicPayment = pricePerDay * Math.ceil(hours / 24);

        }

        double tax = taxService.tax(basicPayment);

        cr.setInvoices(new Invoices(basicPayment,tax));
    }

    

}
