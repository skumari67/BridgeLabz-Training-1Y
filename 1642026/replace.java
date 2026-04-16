import java.util.*;

public class replace {
    public static void main(String[] args) {
        int num = 1010201;
        int result = 0;
        int place = 1;

        while (num > 0) {
            int digit = num % 10;

            
            if (digit == 0) {
                digit = 1;
            } else if (digit == 1) {
                digit = 0;
            }

            result = result + digit * place;
            place = place * 10;
            num = num / 10;
        }

        System.out.println("Result: " + result);
    }
}
