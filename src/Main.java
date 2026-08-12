import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
//        1.Write a program that prints the numbers from 1 to 100 such that:
//        If the number is a multiple of 3, you need to print "Fizz" instead of that
//        number.
//        If the number is a multiple of 5, you need to print "Buzz" instead of that
//        number.
//        If the number is a multiple of both 3 and 5, you need to print "FizzBuzz"
//        instead of that number.
        System.out.println("*****************************************");
        System.out.println("--prints Numbers from 1 to 100 with Fizz word for number 3 duplicate and FizzBuzz for numbers 3 & 5 duplicate--");
        for (int i = 1 ; i <101 ; i ++){
            if (i % 5 == 0 && i % 3 == 0)
                System.out.println("FizzBuzz");
            else if (i % 3 == 0)
                System.out.println("Fizz");
            else
                System.out.println(i);
        }





//        2.Write a Java program to reverse a string.
//        Test Data: Input a string: The quick brown fox Expected Output: Reverse
//        string: xof nworb kciuq ehT
        System.out.println("*****************************************");
        System.out.println("--String reversing--");
        System.out.println("Enter a sentence: ");
        String reverseSentence = scanner.nextLine();

        for (int i = reverseSentence.length()-1 ; i >= 0; i--){
            System.out.print(reverseSentence.charAt(i));

        }
        System.out.println();
        System.out.println("*****************************************");

//        3.Write a program to find the factorial value of any number entered
//        through the keyboard.
        System.out.println("--Factorial--");
        System.out.println("Enter a number: ");
        int factorial = scanner.nextInt();
        int multiplication = 1;
        boolean continueing = true;
        while (factorial < 1){
            System.out.println("Enter a number > 0: ");
            factorial = scanner.nextInt();
        }
        for (int i = factorial; i >= 1; i--) {
            multiplication *= i;
        }
        System.out.println("Factorial of " + factorial + " = " + multiplication);




//        4.Two numbers are entered through the keyboard. Write a program to find
//        the value of one number raised to the power of another. (Do not use Java
//        built-in method)
        System.out.println("*****************************************");
        System.out.println("--Power calculator--");
        System.out.println("Enter a number: ");
        int number = scanner.nextInt();
        System.out.println("To the power: ");
        int power = scanner.nextInt();
        int result = 1;

        if (power == 0 && number != 0){
            System.out.println("result is 1");
        }
        else {
            for (int i = 1; i <= power ; i++){
             result *= number;
            }
        }
        if (number == 0)
            System.out.println("0 number is not accepted");
        else
            System.out.println("result is " + result);


//        5.Write a program that reads a set of integers, and then prints the sum of
//        the even and odd integers.
        System.out.println("*****************************************");
        System.out.println("--set with its odd and even sums--");
        int oddSum = 0, evenSum = 0, set;
        System.out.println("Enter integers, to stop enter number 0");
        do{
            set = scanner.nextInt();
            if (set % 2 == 0)
                evenSum += set;
            else
                oddSum += set;

        } while (set != 0);

        System.out.println("sum of odd integers: " + oddSum);
        System.out.println("Sum of even integers: " + evenSum);


//        6.Write a program that prompts the user to input a positive integer. It should then output a message indicating weather the number is prime number
        System.out.println("*****************************************");
        System.out.println("--prime number--");
        System.out.println("Enter a number");
        int prime = scanner.nextInt();
        int divisors = 2;
        for (int i = prime-1 ; i > 1; i--){
            if (prime % i == 0)
                divisors++;

        }
        if (divisors > 2)
            System.out.println("It is not a prime number");
        else
            System.out.println("It is a prime number: ");

//        7.Use a for loop to print headings for four weeks (Weeks 1 - 4). Then use
//        another for loop to print the days (Days 1 -7) for each week.
//        Expected Output:
//        Week 1
//        Day1
//        Day2
//        Day3
//        Day4
//        Day5
//        Day6
//        Day7
//        Week 2
//        Day1
//        Day2
//        ...
        System.out.println("*****************************************");
        System.out.println("--Weeks and days--");
        for (int i = 1; i <=4; i ++){
            System.out.println("Week " + i);
            for (int j = 1; j < 8 ; j++){
                System.out.println("Day " + j);
            }
        }
//        8.Write a program thats check if the word is a palindrome or not. hint: A
//        string is said to be a palindrome if it is the same if we start reading it from
//        left to right or right to left.

        System.out.println("*****************************************");
        System.out.println("--is palindrome--");

        System.out.println("Enter a word: ");
        scanner.nextLine();
        String palindrome = scanner.nextLine();
        int checks = 0;
        int firstIndex = 0;
        int lastIndex = palindrome.length()-1;
        boolean isPalindrome = true;

        if (palindrome.length()>= 1){
            while (checks <= palindrome.length() / 2){
                checks++;
                if (String.valueOf(palindrome.charAt(firstIndex)).equals(String.valueOf(palindrome.charAt(lastIndex)))) {
                    lastIndex--;
                    firstIndex++;
                }
                else {
                    isPalindrome = false;
                    break;
                }
        }


        }
        if (isPalindrome)
            System.out.println("It is a palindrome");
        else
            System.out.println("It is not a palindrome");





    }
}