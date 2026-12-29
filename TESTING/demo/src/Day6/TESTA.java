package Day6;

public class TESTA {
    public static void main(String args[]) {

        String s = "aeszxcgvbjm,rzdxcgvhnm redcfvbjnm";
        System.out.println(s.length());

        // concat
        String s1 = "welcome";
        String s2 = "Medhankar";

        System.out.println(s1.concat(s2));

        // trim()
        String s3 = "                sadasdas            ";
        System.out.println(s3.length());
        s3 = s3.trim();
        System.out.println(s3.length());

        // charAt() return a character based on index

        String s4 = "yoboy";
        System.out.println(s4.charAt(3));

        // contains()

        String s5 = "medhankar is heroo";
        System.out.println(s5.contains("medhankar"));

        // equals() equalsIgnoreCase()

        String s6 = "ABC";
        String s7 = "abc";

        System.out.println(s6.equals(s7));
        System.out.println(s6.equalsIgnoreCase(s7));

        // replace() replace character in string

        String s8 = "yo yo yo yo yo yo yo";
        System.out.println(s8);
        s8 = s8.replace("o", "e");
        System.out.println(s8);

        // substring extract substring from main string

        String s9 = "kya1bolte maam";
        System.out.println(s9.substring(0, 4));

        // toUpperCase(), toLowerCase()

        // split(); split string based on Delimiter
        String s10 = "newdemo@test.com";
        String[] s11 = s10.split("@");
        System.out.println(s11[0]);

        // .toCharArray() convert
        String s12 = "Medhanakar";
        char[] s13 = s12.toCharArray();

        for (char i : s13) {
            System.out.print(i + " ");
        }

    }
}
