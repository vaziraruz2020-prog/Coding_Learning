import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.lang.Integer;


public class bdfd {
    public static List<Integer> minimumPairRemoval(int[] nums) {
        if (nums.length > 50 || nums.length < 1)
            throw new IllegalArgumentException("Invalid input");
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] < -1000 || nums[i] > 1000)
                throw new IllegalArgumentException("Invalid input");
        }

        List<Integer> list = null;

        boolean activator = true;
        boolean isSorted = false;
        int countForSorting = 0;
        while(!isSorted) {
            while (activator) {
                for (int i = 0; i < nums.length; i++) {
                    if (i == (nums.length - 1) && countForSorting == nums.length) {
                        isSorted = true;
                        activator = false;
                        return list;
                    } else if (i == (nums.length - 1) && countForSorting != nums.length) {
                        break;
                    } else if (nums[i] < nums[i + 1]) {
                        countForSorting += 1;
                    }
                }
            }
            list = new ArrayList<>(Arrays.stream(nums).boxed().toList());
            var counting = 0;

            int minValue1 = list.getLast();
            int minValue2 = list.get(list.size() - 2);

            list.remove((Integer) minValue1);
            list.remove((Integer) minValue2);
            list.add(minValue1 + minValue2);
            counting += 1;

        }

        return list;

    }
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

//        int[] arr = {5,2,3,1};
//        System.out.println(minimumPairRemoval(arr));
        int p = 209;
        for (int i = 0; i < 210; i++) {
            if (isPrime(210 - p) && isPrime(p)) {
                System.out.println(p);
            } else {
                p--;
            }
        }


    }
}
