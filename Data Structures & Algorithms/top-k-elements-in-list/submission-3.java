class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();
        for(int i = 0; i < nums.length; i++){
            if(map.containsKey(nums[i])){
                int v = map.get(nums[i]);
                map.put(nums[i], v + 1);
            } else {
                map.put(nums[i], 1);
            }
        }
        List<int[]> list = new ArrayList<>();
       
        for(Map.Entry<Integer, Integer> set : map.entrySet()){
            list.add(new int[]{set.getValue(), set.getKey()});
        }
        list.sort((a, b) -> b[0] - a[0]);
        int[] arr = new int[k];
        for(int i = 0; i < k; i++){
            arr[i] = list.get(i)[1];
        }
        return arr;
    }
    
}
