package Day3;

public class TESTA {
    public static void main(String args[]) {
        int age = 19;
        if (age > 19) {
            System.out.println("kya bolte maaam");
        } else {
            System.out.println("jaa ghr pe ");
        }

        String bloodGroup = "O+";
        switch (bloodGroup) {
            case "O+":
                System.out.println("Tasty blood very common");
                break;
            case "A+":
                System.out.println("IDK 1");
                break;

            case "B+":
                System.out.println("IDK 2");
                break;

            default:
                System.out.println("jaa na bee");
                break;

        }
    }
}
