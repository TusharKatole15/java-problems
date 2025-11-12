package CommonProblems;

import java.util.Arrays;

public class StringSortDesc {
    public static void main(String[] args) {
        String name = "Tushar Katole";

        String str = name.toLowerCase();

        char chars[] = str.toCharArray();

        Arrays.sort(chars);

        for (int i = 0; i < chars.length/2; i++){
            char temp = chars[i];
            chars[i] = chars[chars.length - 1 - i];
            chars[chars.length - 1 - i] = temp;
        }

        for (char k : chars){

            System.out.print(k);

        }




    }
}
