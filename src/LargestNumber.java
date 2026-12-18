
import java.util.Arrays;

public class LargestNumber {

    public static void main(String[] args) {

        int[] nums = {3, 30, 34, 5, 9};

        String result = largestNumber(nums);

        System.out.println("Largest Number: " + result);
    }

    public static String largestNumber(int[] nums) {

        String[] arr = new String[nums.length];

        for (int i = 0; i < nums.length; i++) {
            arr[i] = String.valueOf(nums[i]);
        }

        Arrays.sort(arr, (a, b) -> {
            return (b + a).compareTo(a + b);
        });
        if (arr[0].equals("0")) {
            return "0";
        }
        StringBuilder result = new StringBuilder();

        for (String s : arr) {
            result.append(s);
        }

        return result.toString();
    }
}
