import java.util.Scanner;

public class TestLineCodingSim {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LineCodingSim simulator = new LineCodingSim();

        System.out.print("Enter binary bit stream (e.g., 1011001): ");
        String bits = sc.nextLine().trim();

        try {
            simulator.simulate(bits);
        } catch (IllegalArgumentException e) {
            System.err.println(e.getMessage());
        } finally {
            sc.close();
        }
    }
}
