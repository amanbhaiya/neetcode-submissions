class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        //-4,-1,-1,0,1,2
        List<List<Integer>> list = new ArrayList();
        for(int i = 0; i < nums.length; i++){
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }
            int target = 0 - nums[i];
            int j = i + 1;
            int k = nums.length - 1;
            while(j < k){
                if(nums[j] + nums[k] < target){
                    j++;
                }else if(nums[j] + nums[k] > target){
                    k--;
                }else{
                    List<Integer> cList = new ArrayList();
                    cList.add(nums[i]);
                    cList.add(nums[j]);
                    cList.add(nums[k]);
                    if(!list.contains(cList)){
                        list.add(cList);
                    }
                    j++;
                }
            }
        }
        return list;
    }
}
