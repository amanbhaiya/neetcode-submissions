class Solution {
    public boolean hasDuplicate(int[] nums) {
        Set<Integer> unique = new HashSet<>();
        for(int num : nums){
            System.out.println(num);
            unique.add(num);
        }
        return !(nums.length == unique.size());
    }
}