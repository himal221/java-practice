public class grades {
    public static void main(String[] args) {
        int marks = 85;

        if (marks >= 50) {
            if (marks >= 75) {
                System.out.println("Excellent");
            } else {
                System.out.println("Pass");
            }
        } else {
            System.out.println("Fail");
        }
    }
}
