import java.util.*;

class Leetcode_15 {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> ans=new ArrayList<>();
        

        Arrays.sort(nums);
        
        for(int i=0;i<=nums.length-3;i++){
            if(i>0 && nums[i-1]==nums[i]){
                continue;
            }
            int j=i+1;
            int k=nums.length-1;
            while(j<k){
                int sum=nums[i]+nums[j]+nums[k];
                if(sum==0){
                    List<Integer> ll=new ArrayList<>();
                    ll.add(nums[i]);
                    ll.add(nums[j]);
                    ll.add(nums[k]);
                    ans.add(ll);
                    j++;
                    k--;
                }
                else if(sum>0){
                   
                    k--;
                }
                else{
                    j++;
                }
                while(j>i+1 && j<k && nums[j-1]==nums[j]){
                    j++;
                }
                while(k<nums.length-1 && j<k && nums[k+1]==nums[k]){
                    k--;
                }
                
            }
        }
        return ans;
    }
}