class Solution {
    public int longestArithmetic(int[] nums) {
        int n=nums.length;
        int[] left=new int[n];
        int[] right=new int[n];
        Arrays.fill(left,1);
        Arrays.fill(right,1);
        for(int i=1;i<n;i++)
            left[i]=(i>=2 && nums[i-1]-nums[i-2]==nums[i]-nums[i-1])?left[i-1]+1:2;
        for(int i=n-2;i>=0;i--)
            right[i]=(i<=n-3 && nums[i+2]-nums[i+1]==nums[i+1]-nums[i])?right[i+1]+1:2;
        int res=0;
        for(int num:left)
            res=Math.max(res,num);
        for(int i=0;i<n;i++){
            if(i>=1)
                res=Math.max(res,left[i-1]+1);
            if(i<=n-2)
                res=Math.max(res,right[i+1]+1);
            if(i>=1 && i<=n-2 && (nums[i+1]-nums[i-1])%2==0){
                int d=(nums[i+1]-nums[i-1])/2;
                int l=(i>=2 && nums[i-1]-nums[i-2]==d)?left[i-1]:1;
                int r=(i<=n-3 && nums[i+2]-nums[i+1]==d)?right[i+1]:1;
                res=Math.max(res,l+1+r);
            }
        }
        return Math.min(res,n);
    }
}