package Day2;

public class TESTA {
    public static void main(String args[]) {
        // concatenation

        int a = 212, b = 3278;
        System.out.println("yeah boy" + a + " " + b);

        float noo = 31.10f;
        System.out.println(noo);

        final int yo = 99;
        // yo = 3;

        // ternary operators ? :

        // var= exp ? expressionIfTrue : expressionIfFalse

        int no = 10, yes = 100;
        int aye = (no > yes) ? 0 : 1;

        System.out.println(aye);

        int intA = 5, intB = 9;

        intA = intB + intA;
        intB = intA - intB;
        intA = intA - intB;

        System.out.println(intA + " " + intB);

    }
}
