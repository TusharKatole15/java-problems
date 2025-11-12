package CommonProblems;

public class PalindromeNumber {
    public static void main(String[] args) {
        int num = -121;

        int value = num;

        int reverse = 0;

        while (value != 0){

            if (num < 0){
                break;
            }
            reverse = reverse * 10 + value % 10;
            value /= 10;

        }

        if (reverse == num && num > 0){
            System.out.println("It is a palindrome number.");
        } else {
            System.out.println("It is not a palindrome number.");
        }

    }
}
