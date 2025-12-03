package LambdaPractice;

public class Test {

    public static void main(String[] args) {
        Calculator c =(a,b)-> System.out.println(a+b);

        c.add(30,20);
    }
}
