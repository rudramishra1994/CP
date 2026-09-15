class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        Arrays.sort(nums);
        List<List<Integer>> result = new ArrayList<>();
        for (int i = 0; i < nums.length - 3; i++) {
            if( i > 0 && nums[i] == nums[i-1]) continue; //already covered by the first appearance of num[i];
            for (int j = i+1; j < nums.length-2; j++) {
                if( j > i+1 && nums[j] == nums[j-1]) continue;
                long remaining = (long)target - nums[i] - nums[j];
                int lo = j + 1,  high = nums.length - 1;
                while (lo < high) {
                    long sum = (long) nums[lo] + nums[high]; 
                    if(sum == remaining) {
                        result.add(Arrays.asList(nums[i],nums[j],nums[lo],nums[high]));
                        int loVal = nums[lo];
                        int hiVal = nums[high];
                        while(lo < high && nums[lo] == loVal) lo++;
                        while(lo < high && nums[high]==hiVal) high--;
                    } else if (sum > remaining) high -- ;
                    else lo++;

                }
            }

        }

        return result;
    }
}