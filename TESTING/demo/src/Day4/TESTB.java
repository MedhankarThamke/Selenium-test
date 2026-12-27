package Day4;

public class TESTB {
    public static void main(String args[]) {
        // array
        int[] yoyoo = new int[12];
        int[] yo = { 1, 2, 3, 4, };

        System.out.println(yo.length);
        System.out.println(yo[0]);

        for (int i = 0; i <= yo.length - 1; i++) {
            System.out.println(yo[i]);
        }

        // enhanced for loop
        // for (dataType item : arrayOrCollection) {
        // // Code to execute using 'item'
        // }

        String[] namesOfBikes = { "Honda", "Hero", "jawa", "Royal Enfield" };

        for (String a : namesOfBikes) {
            System.out.println(a);
        }

    }
}
