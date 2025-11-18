public class Main {
    public static void main(String[] args) {
        Addition add = new Addition();
        Subtraction sub = new Subtraction();

        int a = 10;
        int b = 5;

        System.out.println("Addition: " + add.add(a, b));
        System.out.println("Subtraction: " + sub.subtract(a, b));
    }
}
