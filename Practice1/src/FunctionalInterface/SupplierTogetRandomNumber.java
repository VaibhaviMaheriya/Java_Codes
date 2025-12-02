package FunctionalInterface;

import java.util.Random;
import java.util.function.Supplier;

public class SupplierTogetRandomNumber {
    public static void main(String[] args) {
        Supplier<Integer> randomnum = () -> new Random().nextInt(100);

        System.out.println("RandomNumber: "+ randomnum.get());


    }
}
