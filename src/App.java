public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello World");

        int Number_one = 55,
            Number_two = 23;

        int result = sum(Number_one, Number_two);
        System.out.println("The result is : " + result);
    }

    public static int sum(int a, int b) {
    return a + b;
    }

    public static int subtract (int a, int b) {
        return a - b;
    }
}

