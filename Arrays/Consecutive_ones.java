class Consecutive_ones {
    public static int findMaxConsecutiveOnes(int[] nums) {
        int max=0,i;
        int count=0;
        for(i=0;i<nums.length;i++)
        {
            if(nums[i]==1){

            count++;
            if(count>max)
            max=count;     
            }
            else
            count=0;        
        }
        return max;
    }
    public static void main(String[] args)
    {
        int[] nums={1,0,1,1,1,0,1,1};
        System.out.println(findMaxConsecutiveOnes(nums));
    }
    
}