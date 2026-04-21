import java.util.*;

class Solution {
    public int removeDuplicates(int[] nums) {
        Set<Integer> arr = new LinkedHashSet<>();

        for (int i = 0; i < nums.length; i++) {
            arr.add(nums[i]);
        }

        int j = arr.size();
        int i = 0;

        for (int k : arr) {
            nums[i] = k;
            i++;
        }

        return j;
    }
}

public class  Remove_Duplicate_from_Sorted_Array {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt(); // size
        int[] nums = new int[n];

        // input array
        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }

        Solution obj = new Solution();
        int k = obj.removeDuplicates(nums);

        // output
        System.out.println("Length: " + k);

        for (int i = 0; i < k; i++) {
            System.out.print(nums[i] + " ");
        }
    }
}

