package Day4;

public class TESTC {
    public static void main(String args[]) {
        String[] namesOfBikes = { "Honda", "Hero", "jawa", "Royal Enfield" };

        // for (String a : namesOfBikes) {
        // System.out.println(a);
        // }

        String[][] namesAndBrandOfBikes = new String[2][3];
        namesAndBrandOfBikes[0][0] = "honda unicorn";
        namesAndBrandOfBikes[0][1] = "honda CB350";
        namesAndBrandOfBikes[0][2] = "honda activa";

        namesAndBrandOfBikes[1][0] = "RE classic";
        namesAndBrandOfBikes[1][1] = "RE hunter";
        namesAndBrandOfBikes[1][2] = "RE meteor";

        System.out.println(namesAndBrandOfBikes.length); // number of row
        System.out.println(namesAndBrandOfBikes[0].length); // number or column

        for (int r = 0; r < namesAndBrandOfBikes.length; r++) {
            for (int c = 0; c < namesAndBrandOfBikes[r].length; c++) {
                System.out.print(namesAndBrandOfBikes[r][c] + ", ");

            }
            System.out.println();
        }

        for (String arr[] : namesAndBrandOfBikes) {
            for (String x : arr) {
                System.out.print(x + " ");
            }
            System.out.println();
        }
    }
}
