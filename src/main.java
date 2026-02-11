import java.util.ArrayList;
import java.util.Scanner;

public class main {
    //Problem 1
//    public static void main(String[] args) {
//        Scanner input = new Scanner(System.in);
//        System.out.print("Enter a string: ");
//        String s = input.nextLine();
//        System.out.println("Reversed: " + reverse(s));
//    }
//    public static String reverse(String s) {
//        String result = "";
//        for (int i = 0; i < s.length(); i++) {
//            result += s.charAt(s.length()-1-i);
//        }
//        return result;
//    }

    //Problem 2
//    public static void main(String[] args) {
//        Scanner input = new Scanner(System.in);
//        System.out.print("Enter a string: ");
//        String s = input.nextLine();
//        System.out.print("Enter a symbol: ");
//        char sym = input.next().charAt(0);
//        System.out.print("Occurency: " + count(s, sym));
//    }
//    public static int count (String str, char a) {
//        int counter = 0;
//        for (int i = 0; i < str.length(); i++){
//            if (str.charAt(i) == a) {
//                counter++;
//            }
//        }
//        return counter;
//    }

    //Problem 3
//        public static void main(String[] args) {
//        Scanner input = new Scanner(System.in);
//        System.out.print("Enter a string: ");
//        String s = input.nextLine();
//        int upper = 0;
//        int lower = 0;
//        for (int i = 0; i<s.length(); i++) {
//            if (Character.isUpperCase(s.charAt(i))) upper++;
//            else if (Character.isLowerCase(s.charAt(i))) lower++;
//        }
//        System.out.print("Upper: " + upper + "\nLower: " + lower);
//        }

    //Problem 4
//        public static void main(String[] args) {
//            Scanner input = new Scanner(System.in);
//            double[] array = {1,2,3,4,5,6,7,8,9,10};
//            for (int i = 0; i<10; i++){
//                array[i] = input.nextDouble();
//            }
//            System.out.print(indexOfSmallestElement(array));
//        }
//        public static int indexOfSmallestElement (double[] array){
//            double small = array[0];
//            for (int i = 1; i<10; i++){
//                if (small > array[i]){
//                    small = array[i];
//                }
//            }
//            return (int)(small);
//        }

    //problem 5
//    public static void main(String[] args){
//        Scanner input = new Scanner(System.in);
//        System.out.print("Enter a string: ");
//        String s = input.nextLine();
//        System.out.print(sort(s));
//    }
//    public static String sort(String s) {
//        char[] arr = s.toCharArray();
//        for (int i = 0; i<s.length() - 1; i++) {
//            for (int j = 0; j<s.length() - i - 1; j++) {
//                if (arr[j] > arr[j+1]) {
//                    char temp = arr[j];
//                    arr[j] = arr[j+1];
//                    arr[j+1] = temp;
//                }
//            }
//        }
//        s = new String(arr);
//        return s;
//    }

    //Problem 6
//        public static void main(String[] args) {
//            Scanner input = new Scanner(System.in);
//            System.out.print("Enter array size: ");
//            int n = input.nextInt();
//            int[] arr = new int[n];
//            System.out.println("Enter " + n + " integers:");
//            for (int i = 0; i<n; i++) {
//                arr[i] = input.nextInt();
//            }
//            if (isConsecutiveFour(arr)) {
//                System.out.print("The list has consecutive fours");
//            }
//            else System.out.print("The list does not have consecutive fours");
//        }
//        public static boolean isConsecutiveFour(int[] values) {
//            int count = 1;
//            for (int i = 0; i< values.length - 1; i++) {
//                if (count == 4) {
//                    return true;
//                }
//                if (values[i] == values[i+1]) {
//                    count++;
//                }
//                else if (values[i] != values[i+1]) {
//                    count = 1;
//                }
//            }
//            return false;
//
//        }

    //problem 7
//    public static void main(String[] args) {
//            Scanner input = new Scanner(System.in);
//            int[] arr = new int[10];
//            System.out.println("Enter " + 10 + " integers:");
//            for (int i = 0; i<10; i++) {
//                arr[i] = input.nextInt();
//            }
//            int[] godars = removeDuplicates(arr);
//            for (int i = 0; i < godars.length; i++) {
//                System.out.print(godars[i] + " ");
//            }
//    }
//    public static int[] removeDuplicates(int[] arr) {
//        int[] goodarr = new int[10];
//        for (int i = 0; i < arr.length-1; i++) {
//            for (int j = 0; j < arr.length - i- 1; j++) {
//                if (arr[j] > arr[j + 1]) {
//                    int temp = arr[j];
//                    arr[j] = arr[j + 1];
//                    arr[j + 1] = temp;
//                }
//
//            }
//        }
//        goodarr[0] = arr[0];
//        int counter = 1;
//        for (int i = 0; i<9; i++) {
//            if (arr[i] != arr[i+1]) {
//                goodarr[counter] = arr[i+1];
//                counter++;
//            }
//        }
//        int[] result = new int[counter];
//        for (int i = 0; i < counter; i++) {
//            result[i] = goodarr[i];
//        }
//
//        return result;
//    }

    //Problem 8
//        public static void main(String[] args){
//        Scanner input = new Scanner(System.in);
//        System.out.print("Enter a string: ");
//        String s = input.nextLine();
//        System.out.println("Vowels: " + countVowels(s));
//        System.out.print("Consonants: " + countConsonants(s));
//    }
//    public static int countVowels(String s){
//            int count = 0;
//                for (int i = 0; i<s.length(); i++) {
//                    if (Character.isLetter(s.charAt(i))){
//                        if (s.charAt(i) == 'a' || s.charAt(i) == 'o' ||
//                                s.charAt(i) == 'u' || s.charAt(i) == 'e' ||
//                                s.charAt(i) == 'i'){
//                            count++;
//                        }
//                    }
//                }
//                return count;
//    }
//    public static int countConsonants(String s){
//        int count = 0;
//        for (int i = 0; i<s.length(); i++) {
//            if (Character.isLetter(s.charAt(i))){
//                if (s.charAt(i) != 'a' && s.charAt(i) != 'o' &&
//                        s.charAt(i) != 'u' && s.charAt(i) != 'e' &&
//                        s.charAt(i) != 'i'){
//                    count++;
//                }
//            }
//        }
//        return count;
//    }

    //Prob;em 9
//    public static void main(String[] args) {
//            Scanner input = new Scanner(System.in);
//            System.out.print("Enter array size: ");
//            int n = input.nextInt();
//            int[] arr = new int[n];
//            System.out.println("Enter " + n + " integers:");
//            for (int i = 0; i<n; i++) {
//                arr[i] = input.nextInt();
//            }
//            System.out.print("Enter k: ");
//            int k = input.nextInt();
//            int[] arr2 = rotateLeft(arr, k);
//            for (int i = 0; i<n; i++) {
//                System.out.print(arr2[i] + " ");
//            }
//    }
//    public static int[] rotateLeft(int[] arr, int k) {
//        int[] arr2 = new int[arr.length];
//        for (int i = k; i<arr.length; i++) {
//            arr2[i-k] = arr[i];
//        }
//        for (int i = 0; i<k; i++) {
//            arr2[arr.length - k + i] = arr[i];
//        }
//        return arr2;
//    }

    //Problem 10
    public static void main(String[] args) {
        String s = "1234-1234 1234 1234";
        s = s.replace("-", "");
        s = s.replace(" ", "");
        long n = Long.parseLong(s);
        System.out.print(n);
    }
}
