import java.util.HashSet;
import java.util.Set;

class Containsduplicate {
    public boolean hashDuplicate(int[] nums) {
        Set<Integer> set = new HashSet<>();

        for(int num : nums) {
            if(set.contains(num)) {
                return true;
            }

            set.add(num);
        }

        return false;
    }

    public static void main(String[] args) {
        Containsduplicate solution = new Containsduplicate();

        int[] nums1 = {1, 2, 3, 3};
        int[] nums2 = {1, 2, 3, 4};

        System.out.println(solution.hashDuplicate(nums1)); // Output: true
        System.out.println(solution.hashDuplicate(nums2)); // Output: false
    }
}
