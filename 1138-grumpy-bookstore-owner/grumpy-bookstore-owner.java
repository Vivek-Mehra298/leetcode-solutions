class Solution {
    public int maxSatisfied(int[] customers, int[] grumpy, int minutes) {

        int base = 0;

        for(int i=0;i<customers.length;i++){
            if(grumpy[i]==0){
                base += customers[i];
            }
        }

        int window = 0;

        for(int i=0;i<minutes;i++){
            if(grumpy[i]==1){
                window += customers[i];
            }
        }

        int max = window;

        int start = 0;

        for(int end=minutes;end<customers.length;end++){

            if(grumpy[end]==1){
                window += customers[end];
            }

            if(grumpy[start]==1){
                window -= customers[start];
            }

            start++;

            max = Math.max(max,window);
        }

        return base + max;
    }
}