public class Main {
    public static void main(String[] args) {
        System.out.println("Hello from May-18 Java program!");

        int principal = 1000;
        double rate = 5.0;
        int years = 2;

        double simpleInterest = (principal * rate * years) / 100;
        double totalAmount = principal + simpleInterest;

        System.out.println("Principal: " + principal);
        System.out.println("Rate: " + rate + "%");
        System.out.println("Years: " + years);
        System.out.println("Simple Interest: " + simpleInterest);
        System.out.println("Total Amount: " + totalAmount);
    }
}