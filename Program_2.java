import java.util.Scanner;

class Program_2 {

    public void generateSeries(int a) {
        int number = 1;

        for (int i = 1; i <= a; i++) {
            System.out.print(number);

            if (i < a) {
                System.out.print(", ");
            }

            number = number + 2;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter value of a: ");
        int a = sc.nextInt();

        Program_2 obj = new Program_2();
        obj.generateSeries(a);
    }
}