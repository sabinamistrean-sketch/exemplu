public class ArraysString {
    public static void main(String[] args) {
        String[] cuvinte = new String[3];
        System.out.println(cuvinte[0] + " " + cuvinte[1] + " " + cuvinte[2]);
        cuvinte[0] = "One";
        cuvinte[1] = "Two";
        cuvinte[2] = "Three";
        String x = cuvinte[0] + " " + cuvinte[1] + " " + cuvinte[2];
        System.out.println(x);

        for (String a : cuvinte) {
            System.out.println(a);
        }
    }
}
