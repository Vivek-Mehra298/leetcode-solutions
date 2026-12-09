class Solution {
    public int findPairs(int[] nums, int k) {
        Arrays.sort(nums);
        int pair=0;
        HashMap<Integer,Integer>map=new HashMap<>();
        for(int num:nums){
            map.put(num,map.getOrDefault(num,0)+1);
        }
        for(int num:map.keySet()){
            if(k==0){
                if(map.get(num)>1){
                    pair++;
                }
            }
            else if(map.containsKey(num+k)){
                pair++;
            }
        }
        return pair;
    }
}