
class Leetcode_28 {
    public int strStr(String h, String n) {
        int i=0;
        int j=0;
        int min=Integer.MAX_VALUE;
        int c=0;
        while(i<h.length() && j<n.length()){
            if(h.charAt(i)==n.charAt(j)){
                c++;
                min=Math.min(min,i);
                j++;
            }
            else{
                c=0;
                min=Integer.MAX_VALUE;
                j=0;
            }
            if(c==n.length()){
                return min;
            }
            i++;

        }
        return -1;
    }
}