package DSA;

// Find the second largest element in an array.

public class SecondLargestElement {

    public static void main(String[] args) {

        int arr[] = {7,34,69,70,43,12,21,34};

        // Iterate loop length - 1 times.

        for (int i = 0; i < 2; i++){

            // Iterate loop length - 1 - i times.
            for (int j = 0; j < arr.length - 1 - i; j++){
                // swapping
                if (arr[j] > arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
        System.out.println(arr[arr.length-2]);
    }

}

