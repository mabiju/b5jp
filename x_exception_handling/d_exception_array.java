package x_exception_handling;

public class d_exception_array {
    public static void main(String[] args) {
        int[] nums = { 12, 34, 56, 78, 98, 76, 54, 44, 32, 20 };
        try {
            for (int i = 0; i <= nums.length; i++) {
            System.out.println(nums[i]);
        }
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array Index Out of Bounds Exception handled." + e);
        }
        
    }
}
