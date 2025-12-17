import java.util.Scanner;

public class ArraysMulti3 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Introduce number of rows: ");
        int row = sc.nextInt();

        System.out.print("Introduce number of columns: ");
        int column = sc.nextInt();

        String[][] animals = new String[row][column];
        animals[1][2] = new String("Tiger");

        for (int i = 0; i < animals.length; i++) {
            for (int j = 0; j < animals[i].length; j++) {
                System.out.print(animals[i][j] + " ");
            }
            System.out.println();
        }
    }
}
