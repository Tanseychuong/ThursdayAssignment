import java.util.Scanner;
public class Main{

    // 1. Print the factorial of a given number.
    // 2. Reverse a number (e.g., input: 1234, output: 4321).
    // 3. Print the Fibonacci sequence up to n terms.
    // 4. Write a program that checks if a number is prime using a loop.
    // 5. Count the number of vowels in a given string.8888
    public static void main(String[] args){
        Scanner inputInt = new Scanner(System.in); // scanner for reading integer numbers
        Scanner inputStr = new Scanner(System.in); // Scanner for reading string
        long num;
        long factorial = 1;
        System.out.println("Enter the number you want to find its factorial: ");
        num = inputInt.nextInt();

        for(long i=num;i>0;i--){
            factorial *=i;
        }
        System.out.println(factorial);

        

        // Task 2, reversing numbers
        // intializing the variables
        int numToReverse;
        int reverse = 0;
        System.out.println("Enter the number you want to reverse");
        numToReverse = inputInt.nextInt();
        while (numToReverse != 0) { // reversing the number with logical algorithm.
            int remainder = numToReverse % 10;
            reverse = reverse * 10 + remainder;
            numToReverse = numToReverse / 10;
        }
        System.out.println(reverse);

        // task 3. Print the Fibonacci sequence up to n terms.
        int number;
        int fibo = 0;
        int firstNum = 0;
        int secondNum = 1;
        //int secondNum = 0;
        System.out.println("Enter the number you are computing");
        number = inputInt.nextInt();
        for(int i = 0; i<number; i++){
            System.out.println(firstNum); // Sending this to the console

            fibo = firstNum + secondNum; // adding two previous numbers
            firstNum = secondNum; // assigning the second value to the first value
            secondNum = fibo; // bringing the final value to the final number to the first value.
        }

        // Task 4 determining the prime number
        int numToCheck = 0; 
        System.out.println("Enter the number you want to check");
        numToCheck = inputInt.nextInt();
        for(int i=1;i==numToCheck;i++)
            if(numToCheck%i==0){
                System.out.println("Number "+numToCheck+" is Prime Number");
            }else{
                System.out.println("Number "+numToCheck+" is Prime Number");
            }

        // Task 5 counting vowel in a string
        String text;
        System.out.println("Enter the string you want test: ");
        text = inputStr.nextLine().toLowerCase();
        String[] listedForm = text.split("");
        int count = 0;
        for (String item : listedForm) {   // for-each loop
            if (item.equals("a")||item.equals("e")||item.equals("i")||item.equals("o")||item.equals("u")) {
                count += 1;
            }
        }
        System.out.println("The number of vowel in your string is: "+count);
        inputInt.close();
        inputStr.close();

    }
}
