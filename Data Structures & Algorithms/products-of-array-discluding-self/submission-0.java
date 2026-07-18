class Solution {
    public int[] productExceptSelf(int[] nums) {
        int totalPrdt = 1;
        int zeroCount = 0;

        for(int i=0;i<nums.length;i++){
            if(nums[i] == 0){
                zeroCount++;
            }else{
                totalPrdt *= nums[i];
            }
        }

        int result[] = new int[nums.length];

        for(int i=0;i<nums.length;i++){
            if(zeroCount>1){
                result[i] = 0;
            } else if(zeroCount == 1){
                if(nums[i] == 0){
                    result[i] = totalPrdt;
                }
            }else{
                result[i] = totalPrdt/nums[i];
            }
        }
        return result;

    }
}