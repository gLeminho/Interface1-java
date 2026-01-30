package service;

public class BrazilTaxService implements TaxService {
    public double tax (double amount){
        if(amount <= 100){
           return amount * 0.20;
        }else{
           return 0.15 * amount;
        }
    }
}
