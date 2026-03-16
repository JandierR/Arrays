import java.util.Arrays;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

//        int[] myFirstArray = new int[10];
//        myFirstArray[0] = 1;
//        System.out.println(myFirstArray[0]);
//
//        double[] arrayTwo = {1.5, 2.5, 3.5, 4.5, 5.5};//Best way to use arrays
//        System.out.println(arrayTwo[2]);
//
//
//
//        int[] newArray;
//        newArray = new int[]{5, 4, 3, 2, 1};
//        for (int i = 0; i < newArray.length; i++) {
//            System.out.println(newArray[i] + " ");
//        }


        System.out.println("Type ten numbers");

        int[] firstArray = getRandomArray(10);//This lets me take 10 random numbers from the getRandomArray method from below which has a bound of 100,
        // which means that those 10 numbers can be from 0 to 100

        System.out.println(Arrays.toString(firstArray));//I have to always type the Arrays class, to find the toString method which will let us read the firstArray.
        // Without the toString it'd be a bunch of numbers and letters

        int[] arr = {1, 2, 3, 4, 5};
        System.out.println(Arrays.toString(arr));

        Arrays.sort(firstArray);//This "sort" lets me sort the arrays from least to greatest.
        System.out.println(Arrays.toString(firstArray));//Always using toString to translate to human words the variable content.

        int[] secondArray = new int[5]; //New array with of type int with 5 variables/fields/values
        Arrays.fill(secondArray, 7); //This fill concept let us take those 5 variables from secondArray and set it with a value, which in this case it'd be 7

        System.out.println(Arrays.toString(secondArray));//It'll print 7,7,7,7,7 (five times)

        int[] thirdArray = getRandomArray(10);
        System.out.println(Arrays.toString(thirdArray));

        int[] fourthArray = Arrays.copyOf(thirdArray, thirdArray.length);
        System.out.println(Arrays.toString(fourthArray));


        Arrays.sort(fourthArray);
        System.out.println(Arrays.toString(thirdArray));
        System.out.println(Arrays.toString(fourthArray));

        int[] smallerArray = Arrays.copyOf(thirdArray, 5);
        System.out.println(Arrays.toString(smallerArray));


        int[] largerArray = Arrays.copyOf(thirdArray, 15);
        System.out.println(Arrays.toString(largerArray));

        String[] sArrays = new String[]{"Mark", "Stacy", "Dung", "Nuria", " Clari"};
        Arrays.sort(sArrays);
        if (Arrays.binarySearch(sArrays, "Mark") >= 1) {
            System.out.println("Mark was found in the list");
        } else {
            System.out.println("Wasn't found");
        }

        int[] s1 = {5, 4, 3, 2, 1};
        int[] s2 = {5, 4, 3, 32, 1};

        Arrays.sort(s1);
        Arrays.sort(s2);

        if (Arrays.equals(s1, s2)) {
            System.out.println("They're equal");
        } else {
            System.out.println("They're not equal");
        }


    }

    private static int[] getRandomArray(int len) {

        Scanner scanner = new Scanner(System.in);
        int[] newInt = new int[len];
        for (int i = 0; i < len; i++) {
            newInt[i] = scanner.nextInt();
        }
        return newInt;
    }
}



