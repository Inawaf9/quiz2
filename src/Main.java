import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        System.out.println("**** 1. reverse String ****");

        System.out.println("Enter a word to reverse it: ");
        String word1 = input.nextLine();

        for(int i = 1; i <= word1.length(); i++){
            System.out.print(word1.charAt(word1.length() -i));
        }
        System.out.println("");

        System.out.println("**** 2. Count vowels on word ****");

        System.out.println("Enter a word: ");
        String word2 = input.nextLine();
        int count = 0;

        for(int i = 0; i < word2.length(); i++){
            if(word1.toLowerCase().charAt(i) == 'a' || word1.toLowerCase().charAt(i) == 'e' || word1.toLowerCase().charAt(i) == 'i' || word1.toLowerCase().charAt(i) == 'o' || word1.toLowerCase().charAt(i) == 'u') count++;
        }
        System.out.println("Number of vowels: " + count);

        System.out.println("**** 3. Check palindrome word **** ");

        System.out.println("Enter a word: ");
        String word3 = input.nextLine();
        boolean check = true;
        for (int i = 1; i < word3.length(); i++){
            if(word3.toLowerCase().charAt(i - 1) != word3.toLowerCase().charAt(word3.length() - i)){
                check = false;
            }
        }

        if(check) System.out.println(word3 + " is palindrome");
        else System.out.println(word3 + " is not palindrome");

        System.out.println("**** 4. Get sum and average of numbers");

        System.out.println("Enter array size : ");
        int size = input.nextInt();

        int[] arr = new int[size];
        int sum = 0;

        for(int i = 0; i < size; i++){
            arr[i] = input.nextInt();
            sum += arr[i];
        }

        System.out.println("Sum: " + sum);
        System.out.println("Average: " + ((double) sum/size));

        System.out.println("**** 5. find smallest and largest numbers in array ****");
        int[] arr2 = {15,8,23,4,19,7};
        int smallNumber = arr2[0];
        int largeNumber = arr2[0];

        System.out.println(Arrays.toString(arr2));
        for(int i = 0; i < arr2.length; i++){
            if(smallNumber >= arr2[i]) smallNumber = arr2[i];
            else if(largeNumber <= arr2[i]) largeNumber = arr2[i];
        }
        System.out.println("Small number: " + smallNumber);
        System.out.println("Large number: " + largeNumber);

        System.out.println("**** 6. find all even and odd numbers in array ****");

        int[] arr3 = {12,7,4,9,8,15,20};
        int oddNumbers = 0;
        int evenNumbers = 0;

        System.out.println(Arrays.toString(arr3));
        for(int i = 0; i < arr3.length; i++){
            if(arr3[i] % 2 == 0) ++evenNumbers;
            else ++oddNumbers;
        }
        System.out.println("Even numbers: " + evenNumbers);
        System.out.println("Odd numbers: " + oddNumbers);

        System.out.println("**** 7. Find index of number in array ****");

        int[] arr4 = {10,25,7,30,25,18};
        System.out.println(Arrays.toString(arr4));

        System.out.println("Enter number:");
        int number1 = input.nextInt();
        boolean found = false;
        int index = 0;

        for(int i = 0; i < arr4.length; i++){
            if(number1 == arr4[i]) {
                found = true;
                index = i;
                break;
            }
        }
        if(found) System.out.println("Number found at index: " + index);
        else System.out.println("Number not found");

        System.out.println("**** 8. Find repeat of number in array ****");

        int[] arr5 = {5,2,5,8,5,9,2};

        System.out.println(Arrays.toString(arr5));

        System.out.println("Enter number:");
        int number2 = input.nextInt();
        int appear = 0;

        for(int i = 0; i < arr5.length; i++){
            if(number2 == arr5[i]) appear++;
        }

        System.out.println(number2 + " appears " + appear + " times");

        System.out.println("**** 9. Reversed Array **** ");

        int[] arr6 = {10,20,30,40,50};
        System.out.println("Original Array: " + Arrays.toString(arr6));
        System.out.print("Reversed Array: ");
        for(int i = arr6.length -1; i >= 0; i--){
            System.out.print(arr6[i] + " ");
        }
        System.out.println("");

        System.out.println("**** 10. Find Second large number ****");

        int[] arr7 = {10,25,8,25,17,30};

        System.out.println(Arrays.toString(arr7));

        int temp;
        for(int i = 0; i < arr7.length; i++){
            for(int j = 0; j < arr7.length -1; j++){
                if(arr7[j + 1] <= arr7[j]){
                    temp = arr7[j];
                    arr7[j] = arr7[j+1];
                    arr7[j+1] = temp;
                }
            }
        }

        System.out.println("Second largest: " + arr7[arr7.length -2]);

        System.out.println("**** 11. Delete duplicates ****");

        int[] arr8 = {4,2,7,2,4,9,1};
        ArrayList<Integer> arraylist1 = new ArrayList<>();
        arraylist1.add(arr8[0]);

        for(int i = 0; i < arr8.length; i++){
            if(!arraylist1.contains(arr8[i])) arraylist1.add(arr8[i]);
        }

        System.out.println("Array with duplicates: " + Arrays.toString(arr8));
        System.out.println("Array without duplicates: " + arraylist1);

        System.out.println("**** 12. Put all zeros int the end of array ****");

        int[] arr9 = {0,5,0,3,8,0,2};
        ArrayList<Integer> arraylist2 = new ArrayList<>();

        for(int i = 0; i < arr9.length; i++){
            if(arr9[i] != 0) arraylist2.add(arr9[i]);
        }
        for(int i = 0; i < arr9.length; i++){
            if(arr9[i] == 0) arraylist2.add(arr9[i]);
        }

        System.out.println("Original Array: " + Arrays.toString(arr9));
        System.out.println("Avter move zeros in the end" +arraylist2);
    }
}
