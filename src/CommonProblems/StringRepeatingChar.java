package CommonProblems;

public class StringRepeatingChar {

    public static void main(String[] args) {

        String name = "Tushar Katole";
        String str = name.toLowerCase();

        String checked = "";

        for (int i = 0; i < str.length(); i++){

            char currentChar = str.charAt(i);

            int count = 0;

            if (checked.indexOf(currentChar) == -1){

                for (int j = 0; j < str.length(); j++){

                    if (str.charAt(j) == currentChar){
                        count++;
                    }
                }
                checked += currentChar;
            }
            if (count > 1){
                System.out.println("Character " + currentChar + " repeats " + count  + " times.");
            }
        }

    }
}
