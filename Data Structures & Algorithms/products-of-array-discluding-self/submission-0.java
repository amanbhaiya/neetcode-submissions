class Solution {
    public int[] productExceptSelf(int[] nums) {
        int p = 0;
        int[] pArr = new int[nums.length];
        while(p < nums.length){
            if(p > 0){
                pArr[p] = nums[p - 1] * pArr[p - 1];
            }else{
                pArr[p] = 1;
            }
            p++;
        }
        int s = nums.length - 1;
        int[] sArr = new int[nums.length];
        while(s >= 0){
            if(s < nums.length - 1){
                sArr[s] = nums[s + 1] * sArr[s + 1];
            }else{
                sArr[s] = 1;
            }
            s--;
        }
        int[] res = new int[nums.length];
        for(int i = 0; i < nums.length; i++){
            res[i] = pArr[i] * sArr[i];
        }
        return res;
    }
}  
