
class Leetcode_41 {
    public int firstMissingPositive(int[] nums) {
        // HashSet<Integer> set=new HashSet<>();
        // for(int i=0;i<nums.length;i++){
        //     if(nums[i]>=0){
        //         set.add(nums[i]);
        //     }
        // }
        // int c=1;
        // while(true){
        //     if(!set.contains(c)){
        //         return c;
        //     }
        //     c++;
        // }

        // cyclic sort
        for(int i=0;i<nums.length;i++){
            while(nums[i]>0 && nums[i]<=nums.length && nums[nums[i]-1]!=nums[i]){
                int k=nums[i]-1;
                int temp=nums[k];
                nums[k]=nums[i];
                nums[i]=temp;
            }
        }
        for(int i=0;i<nums.length;i++){
            if(nums[i]!=i+1){
                return i+1;
            } 
        }
        return nums.length+1;

    }
}