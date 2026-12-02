package LeetCodes;

public class RemoveDuplicatesFromSortedArray {
    public static void main(String[] args) {
        int[] nums = new int[3];
        nums[0] = 1;
        nums[1] = 1;
        nums[2] = 2;
        int[] expectedNums = removeDuplicates(nums);
        for (int i = 0; i < expectedNums.length; i++) {
            System.out.print(expectedNums[i] + ", ");
        }
    }

    private static int[] removeDuplicates(int[] nums) {
        int[] expectedNums = new int[nums.length];
        boolean dupeFlag = false;
        int temp;
        for (int i = 0; i < nums.length; i++) {
            temp = nums[i];
            for (int j = i + 1; j < nums.length; j++) {
                if (temp == nums[j]) {
                    dupeFlag = true;
                    break;
                }
            }
            if (dupeFlag) {
                expectedNums[i] = nums[i];
            } else continue;
        }
        return expectedNums;
    }
}
