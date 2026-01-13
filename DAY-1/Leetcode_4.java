
class Leetcode_4 {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int[] arr=new int[nums1.length+nums2.length];
        int i=0;
        int j=0;
        int idx=0;
        while(i<nums1.length && j<nums2.length){
            if(nums1[i]<nums2[j]){
                arr[idx++]=nums1[i];
                i++;
            }
            else if(nums1[i]>nums2[j]){
                arr[idx++]=nums2[j];
                j++;
            }
            else{
                arr[idx++]=nums1[i];
                i++;
                arr[idx++]=nums2[j];
                j++;
            }
        }
        while(i<nums1.length){
            arr[idx++]=nums1[i];
            i++;
        }
        while(j<nums2.length){
            arr[idx++]=nums2[j];
            j++;
        }
        if(arr.length%2==0){
            int a=arr[arr.length/2];
            int b=arr[(arr.length/2)-1];
            double ans=(a+b)/2.0;
            return ans;
        }
        return arr[arr.length/2];
        
    }
}