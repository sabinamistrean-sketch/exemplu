import java.util.Scanner;

public class Arraysmulti2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number of elements that array can store: ");
        int elements = sc.nextInt();
        int [] numbers = new int[elements];
        System.out.println("Lenght of array: " + numbers.length);

        for (elements=0; elements<numbers.length; elements++) {
            numbers[elements] = elements*10;
        }

        for (int a : numbers) {
            System.out.println(a);
        }
    }
    }

