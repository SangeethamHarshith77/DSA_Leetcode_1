import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int n = nums.length;
        Integer cand1 = null, cand2 = null;
        int count1 = 0, count2 = 0;

        // Pass 1: Generalized Boyer-Moore voting for at most two candidates (> n / 3)
        for (int num : nums) {
            if (cand1 != null && cand1 == num) {
                count1++;
            } else if (cand2 != null && cand2 == num) {
                count2++;
            } else if (count1 == 0) {
                cand1 = num;
                count1 = 1;
            } else if (count2 == 0) {
                cand2 = num;
                count2 = 1;
            } else {
                count1--;
                count2--;
            }
        }

        // Pass 2: Verify actual frequencies since Boyer-Moore only finds candidates
        count1 = 0;
        count2 = 0;
        for (int num : nums) {
            if (cand1 != null && num == cand1) {
                count1++;
            } else if (cand2 != null && num == cand2) {
                count2++;
            }
        }

        List<Integer> result = new ArrayList<>();
        if (count1 > n / 3) {
            result.add(cand1);
        }
        if (count2 > n / 3) {
            result.add(cand2);
        }

        return result;
    }
}