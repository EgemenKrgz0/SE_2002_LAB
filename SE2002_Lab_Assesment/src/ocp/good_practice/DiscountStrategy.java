package ocp.good_practice;

public interface DiscountStrategy {
    double apply(double price){

        return price;
    }
}
