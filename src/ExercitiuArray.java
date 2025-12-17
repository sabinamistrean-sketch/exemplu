import java.util.Arrays;

public class ExercitiuArray {
    public static void main(String[] args) {
        int[] valori = {23, 6, 47, 35, 2, 14};
        int media = 0;
        int total = 0;
        int suma = 0;
        for (int i = 0; i < valori.length; i++) {
            total = total + valori[i];
        }
        for (int n : valori) {
            suma = suma + n;
        }

        media = total / valori.length;

        System.out.println(media);

        Arrays.sort(valori);
        System.out.println(Arrays.toString(valori));

        int lungime = valori.length;
        System.out.println(valori[lungime-1]);

        int max = valori[0];
        for (int n = 1; n < valori.length; n++) {
            if (valori[n] > max) {
                max = valori[n];
            }
        }
        System.out.println(max);
    }

}
