class Solution {
    public int[] twoSum(int[] nums, int target) {
        // int i;
        // int j=0;
        // for(i=0;i<=nums.length;i++){
        //     for(j=i+1;j<=nums.length-1;j++){
        //         if(nums[i]+nums[j]==target){
                    
        //     return new int[]{i,j};

        //         }
        //     }
        // }
        // return new int[]{-1,-1};

        HashMap<Integer, Integer> map = new HashMap<Integer, Integer>();

        for(int i = 0; i < nums.length; i++){
            int calc = target - nums[i]; // 9 - 2 = 7 --> 9 - 7 = 2
            if(map.containsKey(nums[i])){
                return new int[]{map.get(nums[i]),i};
            }
            map.put(calc, i);
        }

        return new int[]{-1,-1};

    }
}