import java.util.Scanner;

class Program_3 {

    public void generateSeries(int a) {

        int terms;
        int number = 1;

        // Decide number of terms
        if (a % 2 == 0) {
            terms = a - 1;
        } else {
            terms = a;
        }

        for (int i = 1; i <= terms; i++) {
            System.out.print(number);

            if (i < terms) {
                System.out.print(", ");
            }

            number = number + 2;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter value of a: ");
        int a = sc.nextInt();

       Program_3 obj = new Program_3();
        obj.generateSeries(a);
    }
}
