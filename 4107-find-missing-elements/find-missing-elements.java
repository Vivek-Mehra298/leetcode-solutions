class Solution {
    public List<Integer> findMissingElements(int[] nums) {
        ArrayList<Integer>list=new ArrayList<>();

        HashSet<Integer>set=new HashSet<>();

        int min=nums[0];
        int max=nums[0];

        for(int num:nums){
            min=Math.min(num,min);
            max=Math.max(num,max);
            set.add(num);
        }

        for(int i=min;i<=max;i++)
        {
            if(!set.contains(i)){
                list.add(i);
            }
        }
        return list;


    }
}