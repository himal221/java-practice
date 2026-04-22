import java.util.*;
public class Count_alphaDigitSpecial {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String inp = sc.nextLine();
        int alpha = 0;
        int digits = 0;
        int special = 0;
        int n = inp.length();
        for(int i = 0; i<n ;i++) {
            char ch = inp.charAt(i);

            if( (ch>= 'A' && ch<= 'Z') || (ch>= 'a' && ch<= 'z')) {
                alpha++;
            }
            else if(ch>= '0' && ch<= '9') {
                digits++;
            }
            else {
                special++;
            }
        }
        System.out.println("Alphabets: "+alpha+" ");
        System.out.println("Digits: "+digits+" ");
        System.out.println("Special characters: "+special);
        sc.close();
    }
}