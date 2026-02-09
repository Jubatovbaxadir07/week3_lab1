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
}
