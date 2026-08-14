// import java.sql.SQLOutput;

import java.math.BigInteger;
import java.util.Arrays;
import java.util.ArrayList;
import java.util.List;
//import java.util.Iterator;
import java.util.Scanner;
import java.util.Random;

public class Main {

//    public static int increment(int x) {
//         x += 1;
//         return x;
//    }

//    public static String changeStr(String str)
//    {
//        String result = "";
//        for (int i = 1; i < str.length() - 1; i += 2)
//        {
//            result += str.substring(i, i + 1);
//        }
//        return result;
//    }

//    private static int[] nums = {7, 10, 10, 15, 15, 15, 15, 10, 10, 10, 15, 10, 10};
//    public static int findLongest(int target, int[] nums)
//    {
//        int lenCount = 0;
//        int maxLen = 0;
//
//        for (int k = 0; k < nums.length; k++)
//        {
//            if (nums[k] == target)
//            {
//                lenCount++;
//            }
//
//            else
//            {
//                if (lenCount > maxLen)
//                {
//                    maxLen = lenCount;
//                }
////                else {
////                    lenCount = 0;
////                }
//            }
//        }
//
//        if (lenCount > maxLen)
//        {
//            maxLen = lenCount;
//        }

    /// /        else {
    /// /            lenCount = 0;
    /// /        }
//
//        System.out.println(maxLen);
//        return maxLen;
//    }
    public static boolean isPrime(int number) {

        if (number <= 1) {
            return false;
        }

        for (int i = 2; i <= Math.sqrt(number); i++) {
            if (number % i == 0) {
                return false;
            }
        }


        return true;
    }

    public static void main(String[] args) {

//        Comments are comon >:(     /* */


//        System.out.print("I like sushi :)\n");
//        System.out.println("I love 3");

//        variable = a reusable container for a value
//                         a variable behaves as if it was the value it contains

//        Primitive = simple value stored directly in memory (stack)
//        Reference = memory address (stack) that points to the (heap)

//        Primitive vs Reference
//        ---------     -----------
//        int                string
//        double         array
//        char             object
//        boolean

//        2 Steps to creating a variable
//        -------------------------------
//        1. declaration
//        2. assignment


//        int age = 21;
//        int year = 2026;
//        int q = 3;
//
//        double price= 19.99;
//        double IELTS_score = 8.5;
//        double t = -5.9;
//
//        char grade = 'a';
//        char symbol = '!';
//        char currency = '$';
//
//        boolean isStudent = true;
//        boolean forSale = false;
//
//        String name = " hh!@#$%^&*()_+++===/~`|||:;<>.,?//?{}[]||";


//        Scanner scanner = new Scanner(System.in);

//         USUAL VARIABLES WITH SCANNER

//        System.out.print("Enter ur name: ");
//        String name = scanner.nextLine();
//
//        System.out.print("Enter ur age: ");
//        int age = scanner.nextInt();
//
//        System.out.print("Enter ur gpa: ");
//        double gpa = scanner.nextDouble();
//
//        System.out.print("Are you a student? (true/false): ");
//        boolean isStudent = scanner.nextBoolean();
//
//        if (isStudent) {
//            System.out.println("Ur name is " + name + " and ur age " + age + " y.o. also ur gpa is " + gpa + " likewise you're enrolled as a student" );
//        }   else {
//            System.out.println("Ur name is " + name + " and ur age " + age + " y.o. also ur gpa is " + gpa + " however you aren't enrolled" );
//        }

//        COMMON ISSUES
//        System.out.print(": ");
//        int a = scanner.nextInt();
//        scanner.nextLine(); <-------SOLVING THE PROBLEM WITH THIS DIPSHIT
//
//        System.out.print(":");
//        String c = scanner.nextLine();;
//
//        System.out.println("kdfksdfkossdfkopdf " + a + c);

//        scanner.close();

//        Calculate area of a rectangle

//        double width = 0;
//        double height = 0;
//        double area = 0;
//
//        Scanner scanner = new Scanner(System.in);
//
//        System.out.print("Enter the width: ");
//        width = scanner.nextDouble();
//
//        System.out.print("Enter the height: ");
//        height = scanner.nextDouble();
//
//        area = width * height;
//
//        System.out.println("The area is: " + area + "cm²");
//
//
//        scanner.close();


//        MAD LIBS GAMES

//        Scanner scanner =  new Scanner(System.in);
//
//        String adj1;
//        String noun1;
//        String adj2;
//        String v1;
//        String adj3;

//        System.out.print("Enter an adj1 (description): ");
//        adj1 = scanner.nextLine();;
//        System.out.print("Enter a noun (animal or person): ");
//        noun1 = scanner.nextLine();;
//        System.out.print("Enter an adj2 (description): ");
//        adj2 = scanner.nextLine();;
//        System.out.print("Enter a v1 end with -ing (action): ");
//        v1 = scanner.nextLine();;
//        System.out.print("Enter an adj3 (description): ");
//        adj3 = scanner.nextLine();;

//        System.out.println("Today I went to a " + adj1 + " zoo.");
//        System.out.println("In a exhibit, I sae a " + noun1 + ".");
//        System.out.println(noun1 + " was " + adj2 + " and " + v1 + "!");
//        System.out.println("I was " + adj3 + "!");

//        scanner.close();


//     Arithmetic Operators

//        Scanner scanner = new Scanner(System.in);
//
//        int x;
//        int y;
//        String PlusOrMinus;
//        boolean plusOrMinus;
//        int z;
//
//        System.out.print("Enter x (int): ");
//        x = scanner.nextInt();
//        scanner.nextLine();
//        System.out.print("Enter y (int): ");
//        y = scanner.nextInt();;
//        scanner.nextLine();
//        System.out.print("Enter plus or minus: ");
//        PlusOrMinus = scanner.nextLine();;
//
//        plusOrMinus = PlusOrMinus.equals("plus");
//
//        if (plusOrMinus) {
//            z = x + y;
//            System.out.println(z);
//        } else {
//            z = x - y;
//            System.out.println(z);
//        }
//
//        scanner.close();


//        ORDER OF OPERATIONS [P-E-M-D-A-S]

//        1. Parentheses
//        2. Exponents
//        3. Multiplication
//        4. Division
//        5. Addition
//        6. Subtraction


//        SHOPPING CART PROGRAM

//        Scanner scanner = new Scanner(System.in);
//
//        String item;
//        double price;
//        int quantity;
//        char currency = '$';
//        double total;
//
//        System.out.print("What item would you like to buy? ");
//        item = scanner.nextLine();
//
//        System.out.print("What is the price for each? ");
//        price = scanner.nextDouble();
//
//        System.out.print("How many would you like? ");
//        quantity = scanner.nextInt();
//
//        total = price * quantity;
//
//        System.out.println("\nYou have bought " + quantity + " " + item + "/s");
//        System.out.println("Your total is " + currency + total);
//
//
//
//        scanner.close();


//        if Statements

//        Scanner scanner = new Scanner(System.in);
//
//        String name;
//        int age;
//        String IsStudent;
//        boolean isStudent;
//
//        System.out.print("What's your name?");
//        name = scanner.nextLine();
//
//        System.out.print("Are you a student? (Y/N) ");
//        IsStudent = scanner.nextLine();
//
//        System.out.print("How old are you?");
//        age = scanner.nextInt();
//        scanner.nextLine();
//
//
//        if (name.isEmpty()) {
//            System.out.println("You didnt enter your name!");
//        } else {
//            System.out.println("Hi " + name + "!");
//        }
//
//        isStudent = IsStudent.equals("Y");
//
//        if (isStudent) {
//            System.out.println("You're a student!");
//        } else {
//            System.out.println("You aren't a student!");
//        }
//
//        if (age >= 65) {
//            System.out.println("You're a senior!");
//        } else if (age > 17) {
//            System.out.println("You're an adult!");
//        } else if (age >= 13 && age <= 17) {
//            System.out.println("You're a teenager!");
//        } else if (age <= 12 && age > 3) {
//            System.out.println("You're a child!");
//        } else if (age <= 3) {
//            System.out.println("You're a baby!");
//        } else if (age == 0) {
//            System.out.println("You're a baby!");
//        } else {
//            System.out.println("You haven't born yet!");
//        }
//
//        scanner.close();


//        Random

//        Random random = new Random();
//
//        int num;
//
//        num = random.nextInt(1,100);
//
//        System.out.println(num);


//        Math

//        double result;
//
//        result = Math.pow(2, 25);
//        System.out.println(result);
//        result = Math.abs(-100);
//        System.out.println(result);
//        result = Math.sqrt(81);
//        System.out.println(result);
//        result = Math.round(6.5);
//        System.out.println(result);
//        result = Math.round(6.4);
//        System.out.println(result);
//        result = Math.ceil(6.5);
//        System.out.println(result);
//        result = Math.floor(6.5);
//        System.out.println(result);
//        result = Math.max(1000,1200);
//        System.out.println(result);
//        result = Math.min(1000,1200);
//        System.out.println(result);

        // HYPOTENUSE c = Math.sqrt(a² + b²)

//        Scanner scanner = new Scanner(System.in);
//
//        double a
//        double b;
//        double c;
//
//        System.out.print("Type the length of side a: ");
//        a = scanner.nextDouble();
//
//        System.out.print("Type the length of side b: ");
//        b = scanner.nextDouble();
//
//        c = Math.sqrt(Math.pow(a, 2) + Math.pow(b,2));
//        System.out.println("The length of side c = " + c);
//        scanner.nextLine();
//
//        double r;
//
//        System.out.print("Type the length of radius: ");
//        r = scanner.nextDouble();
//
//        double circumference = 2 * Math.PI  * r;
//        double area = Math.PI * Math.pow(r, 2);
//        double volume = (4.0/3.0) * Math.PI * Math.pow(r, 3);
//
//        System.out.printf("The circumference = %.1fcm \n", circumference);
//        System.out.printf("The area = %.1fcm² \n", area );
//        System.out.printf("The volume = %.1fcm³ \n", volume );
//
//
//        scanner.close();


//        printf - is a method used to format output

//        %[flags][width][.precision][specifier-character]

//        String name = "spongebob";
//        char first = name.charAt(0);
//        int age = 30;
//        double height = 100.5;
//        boolean isEmployed = false;
//
//        System.out.printf("Your name is %s%n", name);
//        System.out.printf("Your name starts with %c%n", first);
//        System.out.printf("Your age is %d%n", age);
//        System.out.printf("Your height is %.1f%n", height);
//
//        if  (isEmployed) {
//            System.out.printf("It's %b, that you're Employed%n", isEmployed);
//        } else {
//            System.out.printf("It's %b, that you're Employed%n", isEmployed);
//        }
//
//        System.out.printf("%s is %d y.o, his name starts with %c, also his is %.1f cm, and it's %b, that he is employed%n", name, age, first, height, isEmployed);
//        System.out.printf("%s is %d y.o%n His name starts with %c%n He is %.1fcm %n It's %b, that he is employed", name, age, first, height, isEmployed);

//        [flags]

//        + = output a plus
//        , = comma grouping separator
//        ( = negative numbers are enclosed in ()
//        space = display a minus if negative, space if positive

//        double price1 = 9000000.99;
//        double price2 = 100000000.15;
//        double price3 = -54000000.01;
//        double price4 = -54000000.01;
//
//        System.out.printf("% ,.2f%n%+,.2f%n%(,.0f%n%+,.2f%n",price1,price2,price3,price4);

//        [width]

//        0 = zero padding
//        number = right justified padding
//        negative number = left justified padding

//        int id1 = 1;
//        int id2 = 23;
//        int id3 = 456;
//        int id4 = 7890;
//
//        System.out.printf("%04d%n%4d%n%-4d%n%04d%n", id1, id2, id3, id4);


//        Compound interest calculator

//        Scanner scanner = new Scanner(System.in);
//
//        double principal;
//        double rate;
//        int timesCompounded;
//        int years;
//        double amount;
//
//        System.out.print("Enter the principal amount: ");
//        principal = scanner.nextDouble();
//
//        System.out.print("Enter the interest rate (in %): ");
//        rate = scanner.nextDouble() / 100;
//
//        System.out.print("Enter the # of times compounded per year: ");
//        timesCompounded = scanner.nextInt();
//
//        System.out.print("Enter the # years: ");
//        years = scanner.nextInt();
//
//        amount = principal * Math.pow(1 + rate / timesCompounded, timesCompounded * years);
//
//        System.out.printf("The amount after %2$d is: $%1$.2f", amount, years);
//
//        scanner.close();


//        Scanner scanner = new Scanner(System.in);
//
//        int a;
//        int b;
//
//
//        System.out.print("Enter the first number, that is smaller than 10^10: ");
//        a = scanner.nextInt();
//
//        if (a >= 999999999) {
//            System.out.println("The first number has to be smaller than 10^10");
//        } else {
//            a += 0;
//        }
//
//        System.out.print("Enter the second number, that is smaller than 10^10: ");
//        b = scanner.nextInt();
//
//        if (b >= 999999999) {
//            System.out.println("The second number has to be smaller than 10^10");
//        } else {
//            b += 0;
//        }
//
//        System.out.printf("%d\n", a + b);
//
//        scanner.close();

//        Scanner scanner = new Scanner(System.in);
//
//        int s = 1;

//        s = increment(s);
//        System.out.println(s);
//
//        System.out.println(changeStr("ABCDEF"));
//        String text = "sdjiofd";
//        System.out.println(text.lastIndexOf("d"));
//        int[] num = {7, 10, 10, 15, 15, 15, 15, 10, 10, 10, 15, 10, 10};
//        System.out.println(findLongest(10, num));
//
//        for(inti = 0; i < n; i += 1) {
//            System.out.println(i + " this is an i");
//            for(int j = 0; j < n; j += 1) {
//                System.out.println(j + " this is a j");
//            }
//        }
//
//        System.out.println(" ");
//
//        for(inti = 0; i < n; i += 1) {
//            System.out.println(i + " this is an i");
//            for(int j = i; j < n; j += 1) {
//                System.out.println(j + " this is a j");
//            }
//        }
//
//
//        int var1 = 0;
//        int var2 = 2;
//
//        while ((var2 != 0) && ((var1 / var2) >= 0))
//        {
//            var1 = var1 + 1;
//            var2 = var2 - 1;
//        }
//        System.out.println(var1);
//        System.out.println(var2);
//
//        scanner.close();

//        Scanner scanner = new Scanner(System.in);
//        int n = scanner.nextInt();
//        int[] nums = new int[n];
//        for (int i = 0; i < n; i++) {
//            nums[i] = scanner.nextInt();
//        }
//
//        int numWithoutPair = -1;
//        for (int i = 0; i < nums.length; i++) {
//            boolean hasPair = false;
//            numWithoutPair = nums[i];
//
//
//            for (int j = 0; j < nums.length; j++) {
//                if (i != nums.length - 1 ) {
//                    if (numWithoutPair == nums[j] && j != i) {
//                        hasPair = true;
//                        break;
//                    } else if (numWithoutPair != nums[j] && j != i) {
//                        numWithoutPair = nums[i];
//                    } else if (numWithoutPair != nums[j] && j == i) {
//                        break;
//                    } else {
//                        numWithoutPair = nums[j];
//                    }
//                } else if (i == nums.length - 1) {
//                    if (numWithoutPair == nums[j] && j != i) {
//                        hasPair = true;
//                        break;
//                    } else if (numWithoutPair != nums[j] && j != i) {
//                        numWithoutPair = nums[i];
//                    } else if (numWithoutPair != nums[j] && j == i) {
//                        break;
//                    } else {
//                        numWithoutPair = nums[j];
//                    }
//                } else {
//                    break;
//                }
//            }
//
//            if (!hasPair) {
//                numWithoutPair = nums[i];
//                break;
//            }
//
//        }
//
//        System.out.println(numWithoutPair);
//        scanner.close();

//        Scanner scanner = new Scanner(System.in);
//
//        while (true) {
//            int n = scanner.nextInt();
//            if (n >= 1 && n <= 9999) {
//                if (n % 400 == 0) {
//                    System.out.println("12/09/" + String.format("%04d", n));
//                    break;
//                } else if (n % 4 == 0 && n % 100 != 0) {
//                    System.out.println("12/09/" + String.format("%04d", n));
//                    break;
//                } else {
//                    System.out.println("13/09/" + String.format("%04d", n));
//                    break;
//                }
//            } else {
//                System.out.println("Invalid input");
//                break;
//            }
//        }

//        long n = scanner.nextLong();
//
//        long a = scanner.nextLong();
//        long b = scanner.nextLong();
//        long c = scanner.nextLong();
//
//        if ( (a+b+c) >= n ) {
//            System.out.println("Yes");
//        } else {
//            System.out.println("No");
//        }


//        BigInteger a = scanner.nextBigInteger();
//        BigInteger b = scanner.nextBigInteger();
//        BigInteger c = a.add(b);
//
//        System.out.print(c);

//        while (true)  {
//            int n = scanner.nextInt();
//            if (n >= 1 && n <= 999) {
//                if (n % 400 == 0) {
//                    System.out.println("12/09/" + n);
//                } else if (n % 4 == 0 && n % 100 != 0) {
//                    System.out.println("12/09/" + n);
//                } else {
//                    System.out.println("13/09/" + n);
//                }
//            } else {
//                System.out.println("Invalid input");
//            }
//        }


        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        Integer[] nums = new Integer[n];

        for (int i = 1; i <= n; i++) {
            nums[i - 1] = i;
        }

        List<Integer> list = new ArrayList<>(Arrays.asList(nums));
        list.remove(0);

        Random randomizer = new Random();
        int i = 0;
        int MCfR = 0;

        int v1 = -1;
        int[] AoV1 = new int[2];

        boolean flag = false;

        int counter = 0;


        while (!list.isEmpty()) {
            int rN = -1;
            while (true) {
                rN = randomizer.nextInt(list.size() - MCfR);
                v1 = list.get(rN);
                AoV1[0] = v1;
                if (isPrime(v1)) {
                    list.remove(rN);
                    break;
                }
            }
            System.out.println(AoV1[0]);


//            int previousSize = list.size();
//            list.removeIf(integer -> integer % v1 == 0);
//            int removedCount = previousSize - list.size();
//
//            if (removedCount > 0) {
//                flag = true;
//                i += removedCount;
//            }
//
//            if (!flag) {
//                i++;
//                MCfR += i;
//            } else if (flag) {
//                MCfR += i;
//            }
//
//            counter++;
//
        }
//
//        if (counter % 2 == 0) {
//            System.out.println("Bobur");
//        } else if (counter % 2 != 0) {
//            System.out.println("ALi");
//        }


    }
}