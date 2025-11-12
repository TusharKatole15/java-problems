package CommonProblems;

public class StringReverse {

    public static void main(String[] args) {

        String name = "Tushar Katole";
        char chars[] = name.toCharArray();

        for (int i=0; i < chars.length/2; i++){

            char temp = chars[i];
            chars[i] = chars[chars.length - 1 - i];
            chars[chars.length - i - 1] = temp;

        }


        for (char k : chars){

            System.out.print(k);

        }


    }


}
