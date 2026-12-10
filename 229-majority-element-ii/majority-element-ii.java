class Solution {
    public List<Integer> majorityElement(int[] nums) {
        List<Integer> ans = new ArrayList<>();
        int ele1 = 0, ele2 = 0;
        int cnt1 = 0, cnt2 = 0;

        // Pass 1: Find up to two candidates
        for (int i = 0; i < nums.length; i++) {
            if (cnt1 == 0 && nums[i] != ele2) {
                cnt1++;
                ele1 = nums[i];
            } else if (cnt2 == 0 && nums[i] != ele1) {
                cnt2++;
                ele2 = nums[i];
            } else if (nums[i] == ele1) {
                cnt1++;
            } else if (nums[i] == ele2) {
                cnt2++;
            } else {
                cnt1--;
                cnt2--;
            }
        }

        // Pass 2: Verify actual frequencies
        cnt1 = 0;
        cnt2 = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == ele1) {
                cnt1++;
            }
            if (nums[i] == ele2) {
                cnt2++;
            }
        }

        int threshold = nums.length / 3;
        if (cnt1 > threshold) {
            ans.add(ele1);
        }
        if (cnt2 > threshold && ele2 != ele1) {
            ans.add(ele2);
        }

        return ans;
    }
}
//         Arrays.sort(nums);
        
//         int chk = nums.length / 3;
//         int cnt = 1; // Start at 1 for nums[0]
        
//         for (int i = 1; i < nums.length; i++) {
//             if (nums[i] == nums[i - 1]) {
//                 cnt++;
//             } else {
//                 if (cnt > chk) {
//                     ans.add(nums[i - 1]);
//                 }
//                 cnt = 1;
//             }
//         }
        
//         // Check the final group after the loop finishes
//         if (cnt > chk) {
//             ans.add(nums[nums.length - 1]);
//         }
        
//         return ans;
//     }
// }