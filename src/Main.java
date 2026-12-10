import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Book pasapatee = new Book("PasaPatee","Somchai Saetang",199);
        System.out.println(pasapatee.getDetails());
        pasapatee.updatePrice(500);
        System.out.println(pasapatee.getDetails());
        Book blank = new Book();
        System.out.println(blank.title);

        pasapatee.applyDiscount(-20);
        pasapatee.applyDiscount(0);
        pasapatee.applyDiscount(100.00);
        pasapatee.applyDiscount(150);

        pasapatee.applyDiscount(0.5);
        pasapatee.applyDiscount(25.00);
        pasapatee.applyDiscount(50);

        System.out.println(pasapatee.getDetails());

    }
}
