import java.util.Scanner;
//import java.math.BigInteger;
//import java.sql.SQLOutput;

//import java.util.HashMap;
//import java.util.Map;
//import java.util.HashSet;
//import java.util.Hashtable;
//import java.util.List;
//import java.util.ArrayList;
//import java.util.Arrays;
//import java.lang.Integer;





public class Me {
    //    public int[] twoSum(int[] nums, int target) {
//        int n1 = -1;
//        int n2 = -1;
//        int[] final_arr = new int[2];
//        for (int i = 0; i < nums.length; i++) {
//            for (int j = i + 1; j < nums.length; j++) {
//                if (nums[i] + nums[j] == target) {
//                    final_arr[0] = i;
//                    final_arr[1] = j;
//                    return final_arr;
//                }
//            }
//        }
//        Map<Integer, Integer> map = new HashMap<>();
//        for (int i = 0; i < nums.length; i++) {
//            int cur = nums[i];
//            int x  = target - cur;
//            if (map.containsKey(x)) {
//                return new int[]{map.get(x), i};
//            }
//            map.put(cur, i);
//        }
//        return null;
//    }
//    public List addTwoNumbers(List l1, List l2) {
//        List<Integer> l = new ArrayList<>(0);
//        String str1 = "";
//        l1.sort(Collections.reverseOrder());
//        for (int i = 0; i < l1.size(); i++) {
//            str1 += String.valueOf(l1.get(i));
//        }
//        String str2 = "";
//        l2.sort(Collections.reverseOrder());
//        for (int i = 0; i < l2.size(); i++) {
//            str2 += String.valueOf(l2.get(i));
//        }
//
//        int sum = Integer.parseInt(str1) + Integer.parseInt(str2);
//        String str3 = String.valueOf(sum);
//        for (int i = 0; i < str3.length(); i++) {
//            l.add(Integer.parseInt(str3.substring(i, i + 1)));
//        }
//
//        l.sort(Collections.reverseOrder());
//
//        return l;
//    }
//    public static int fifthEx(int number) {
//        return number * number * number * number * number;
//    }
    public static char shiftLetter(char ch, int shift) {
        shift = shift % 26;

        if (ch >= 'a' && ch <= 'z') {
            return (char) ('a' + (ch - 'a' + shift) % 26);
        }

        else if (ch >= 'A' && ch <= 'Z') {
            return (char) ('A' + (ch - 'A' + shift) % 26);
        }

        return ch;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        if (!scanner.hasNextInt()) return;
//        int n = scanner.nextInt();
//        if (n < 1 || n > 100) return;
//        if (!scanner.hasNext()) return;
//        String str = scanner.next();
//        if (str.isEmpty() || str.length() > 10000) return;

//        int n = scanner.nextInt();
//        int[] arr = new int[n];
//        for (int i = 0; i < arr.length; i++) {
//            arr[i] = scanner.nextInt();
//        }

//        int minValue1 = arr[0];
//        int minValue2 = arr[0];
//        for (int i = 1; i < arr.length; i++) {
//            if (arr[i] < minValue1) minValue1 = arr[i];
//        }
//        for (int i = 1; i < arr.length; i++) {
//            int count = 0;
//            for (int j = 0; j < arr.length; j++) {
//                if (arr[j] == minValue1) {
//                    count++;
//                }
//            }
//            if (arr[i] < minValue2) {
//                if (arr[i] != minValue1) minValue2 = arr[i];
//                else if (arr[i] == minValue1 && count != 1) minValue2 = arr[i];
//            }
//        }
//
//        System.out.println(minValue1);
//        System.out.println(minValue2);
//        List<Integer> list = new ArrayList<>(Arrays.asList(nums));



//        if (!scanner.hasNext()) return;
//        int k = scanner.nextInt();
//        if (k < 1 || k > 100) return;
//        String str = scanner.nextLine();
//        if (str.isEmpty() || str.length() > 10000) return;
//        StringBuilder shiftedText = new StringBuilder();
//
//        for (char c : str.toCharArray()) {
//            shiftedText.append(shiftLetter(c, n));
//        }
//
//        System.out.println(shiftedText.toString());

//        int x = 10;
//        x = fifthEx(x);
//        System.out.println(x);
//        Scanner scanner = new Scanner(System.in);
//
//        if (!scanner.hasNext()) return;
//
//        int n = scanner.nextInt();
//        if (n < 0 || n > 1000000000) return;
//        int m = scanner.nextInt();
//        if (m < 0 || m > 1000000000) return;
//        BigInteger x = BigInteger.valueOf(1);
//
//        if (n == 0 || m == 0) {
//            System.out.println(1);
//
//        } else {
//            for (int i = n; i <= m; i++) {
//                x = x.multiply(BigInteger.valueOf(n));
//                n += 1;
//            }
//
//            String str = x.toString();
//            int count = 0;
//
//
//            for (int i = 0; i < str.length(); i++) {
//                if (str.substring(i, i + 1).equals(String.valueOf('0'))) {
//                    count += 1;
//                }
//            }
//            System.out.println(count);
//        }
//        int num = 1;
//        String minHUY = "";
//        for(int i = 35; i <= 9999999; i++) {
//            num = i * 287;
//            String str = String.valueOf(num);
//          System.out.println(str);
//            if (str.endsWith("2025")) {
//                minHUY = str;
//                break;
//            }
//        }
//        System.out.println(minHUY);


//        String text = scanner.nextLine();
//        int count = 0;
//        int n = 4;
//        int minHUY = 0;
//
//        String str = String.valueOf(n * 287);
//        String str2 = str.substring(str.length() - 4);
//
//        while (str2.equals("2025") == false) {
//            n +=1;
//            System.out.println(n);
//        }

//        System.out.println(n);


//        while (n <= 999) {
//            if (n % 6 == 0) {
//                String str = String.valueOf(n);
//                String char1 = String.valueOf(str.charAt(0));
//                String char2 = String.valueOf(str.charAt(1));
//                String char3 = String.valueOf(str.charAt(2));
//                int intChar1 = Integer.parseInt(char1);
//                int intChar2 = Integer.parseInt(char2);
//                int intChar3 = Integer.parseInt(char3);
//                if (intChar1 > 4  &&  intChar2 > 4 && intChar3 > 4){
//                    count++;
//                }
//            }
//            n += 1;
//        }
//        System.out.println(count);
//
//        int n = scanner.nextInt();
//        int sum = 0;
//
//        String str = String.valueOf(n);
//        for (int i = 0; i < str.length(); i++) {
//            sum += Integer.parseInt(str.substring(i, i + 1));
//        }
//        System.out.println(sum);
//
//        for (int i = 0; i < Integer.MAX_VALUE; i++) {
//            System.out.println(1);
//        }

//        int y = 1;
//        int x = 1;
//
//        while (n-- > 0) {
//            for (int i = 0; i < y; i++) {
//                System.out.print(x + " ");
//                x++;
//            }
//
//            y++;
//            System.out.println();
//        }
//        String str = scanner.nextLine();
//        System.out.println(str.length());
//        for (int i = 0; i < str.length(); i++) {
//            char letter = str.charAt(i);
//            String binary = Integer.toBinaryString((int) letter);
//            System.out.println(binary);
//        }

//        int n = scanner.nextInt();
//        if (n < 1 || n > 1000000000) return;
//
//        if (n % 2 == 0) {
//            System.out.println("Second player");
//        } else if (n % 2 != 0) {
//            System.out.println("First player");
//        } else {
//            return;
//        }
//        int n = scanner.nextInt();
//
//        if (n >= 1 && n <= 9999) {
//            if (n % 400 == 0) {
//                System.out.println("12/09/" + String.format("%04d", n));
//            } else if (n % 4 == 0 && n % 100 != 0) {
//                System.out.println("12/09/" + String.format("%04d", n));
//            } else {
//                System.out.println("13/09/" + String.format("%04d", n));
//            }
//        } else {
//            System.out.println("Invalid input");
//        }

//        int a = scanner.nextInt();
//        int b = scanner.nextInt();
//        int c = scanner.nextInt();
//        if (a <= 0 || a >= b || a >= c || a >= 100) return;
//        if (b <= 0 || b <= a || b >= c || b >= 100) return;
//        if (c <= 0 || c <= b || c <= a || c >= 100) return;
//
//        int x = b - a - 1;
//        int y = c - b - 1;
//
//        if (x > y) {
//            System.out.println(x);
//        } else if (x == 0 & y == 0) {
//            return;
//        } else {
//            System.out.println(y);
//        }


//        int[] arr = new int[2];
//
//        int n1 = scanner.nextInt();
//        if (n1 < -1000000000 || n1 > 1000000000) return;
//
//        int n2 = scanner.nextInt();
//        if (n2 < -1000000000 || n2 > 1000000000) return;
//
//        System.out.println(n2 + " " + n1);
//        arr[0] = n1;
//        arr[1] = n2;
//
//        System.out.println(arr[1]+ " " +arr[0]);

//        System.out.println(n+1);
//        String str = String.valueOf(n);
//        int lastDigit = str.charAt(str.length() - 1);
//        System.out.println(lastDigit);
//        String str = String.valueOf(n);
//        System.out.println(str);
//        int num = Integer.parseInt(str);
//        String secondDigit = str.substring(str.length() -2, str.length() -1);
//        System.out.println(secondDigit);
//        int secondDigit = str.charAt(str.length() - 2);
//        System.out.println(secondDigit);
//        int a = scanner.nextInt();
//        while (a-- > 0) {
//            int b = scanner.nextInt();
//            int[] arr = new int[b];
//            for (int i = 0; i < b; i++) {
//                int num = scanner.nextInt();
//
//                if (num < 1 || num > 1_000_000_000) {
//                    System.out.println("Invalid input");
//                    if (i < 0) {
//                        i = 0;
//                    } else {
//                        i--;
//                    }
//
//                } else {
//                    arr[i] = num;
//                }
//            }
//            var boolean1 = false;
//            var boolean2 = false;
//            for (int i = 0; i < b; i++) {
//                int maxValue = arr[0];
//                if (maxValue < arr[i]) {
//                    boolean1 = true;
//                    break;
//                }
//            }
//            for (int i = 0; i < b; i++) {
//                int minValue = arr[0];
//                if (minValue > arr[i]) {
//                    boolean2 = true;
//                    break;
//                }
//            }
//            if (boolean1 || boolean2) {
//                System.out.println("YES");
//            } else if (arr.length == 1) {
//                System.out.println("YES");
//            } else {
//                System.out.println("NO");
//            }
//        }


//        int[] arr = new int[3];
//        for (int i = 0; i < 3; i++) {
//            arr[i] = scanner.nextInt();
//        }
//        int maxValue = arr[0];
//        for (int i = 1; i < 3; i++) {
//            if (maxValue < arr[i]) {
//                maxValue = arr[i];
//            }
//        }
//        System.out.println(maxValue);
//        int n = scanner.nextInt();
//        if (n < 1) return;
//        long square = (long) Math.pow(n, 2);
//        System.out.println(square);
//        if (n < 1 || n > 6) return;
//        if (n == 6) {
//            System.out.println(1);
//        } else if (n == 5) {
//            System.out.println(2);
//        } else if (n == 4) {
//            System.out.println(3);
//        }  else if (n == 3) {
//            System.out.println(4);
//        }  else if (n == 2) {
//            System.out.println(5);
//        }  else if (n == 1) {
//            System.out.println(6);
//        }

//        if (n < 0 || n > 10000) return;
//
//        for (int i = 1; i <= n; i++) {
//            int h = scanner.nextInt();
//            if (h < 0 || h > 5000) return;
//            int d = scanner.nextInt();
//            if (d < 0 || d > 5000) return;
//            int g = scanner.nextInt();
//            if (g < 0 || g > 5000) return;
//
//            if ((h >= 200 && h <= 300) && d >= 50 && g >= 150) {
//                System.out.println("YES");
//            } else {
//                System.out.println("NO");
//            }
//        }


//        int n = scanner.nextInt();
//        if (n < 3 || n > 50) return;
//        System.out.println(n - 3);

//        int sardor = (n / 3) * 2;
//        int dilshod_rustam = (n - sardor) / 2;
//        System.out.println(dilshod_rustam);
//        System.out.println(sardor);
//        System.out.println(dilshod_rustam);


//        if (n < 1 || n == 100) return;
//
//        String str = "" + n;
//        String reverse = new StringBuilder(str).reverse().toString();
//
//        if (str.equals(reverse)) {
//            System.out.println("NO");
//        } else {
//            System.out.println("YES");
//        }
//
//        System.out.println((int)Math.pow(n, 2) * n );

//
//        System.out.println((int)Math.pow(n, 2));
//
//        if (n < 1 || n > 1000) return ;
//        int k = scanner.nextInt();
//        if (k < 1 || k > 1000) return ;
//        if (n > k) return ;
//        int count = 0;
//
//        int[] arr = new int[k - n + 1];
//        count = arr.length;
//        System.out.println(count);

//        int j = scanner.nextInt();
//        if (j < 1 || j > 1000) return ;
//        int qualityOfDesks = (int)Math.ceil((double) (n + k + j) /2);
//        System.out.println(qualityOfDesks);
//        int quotient = k / n;
//        int remainder = k % n;
//        System.out.println(quotient);
//        System.out.println(remainder);
//        Integer[] nums = new Integer[n];
//
//        for (int i = 1; i <= n; i++) {
//            nums[i - 1] = i;
//        }
//
//        List<Integer> list = new ArrayList<>(Arrays.asList(nums));
//        list.remove(0);
//
//        Random randomizer = new Random();
//
//        var counter = 0;
//        for (int i = 2; i <= n; i++) {
//            if (Main.isPrime(i)) {
//                counter++;
//            }
//        }

//


    }
}
