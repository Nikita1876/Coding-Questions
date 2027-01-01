class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int result[] = new int[nums1.length];
        boolean ok = false;
        int r = 0;
        for(int i : nums1){
            result[r] = -1;
            ok = false;
            for(int j : nums2)
            {
                if(i == j)
                    ok = true;
                if(j > i && ok){
                    result[r] = j;
                    break;
                }
            }
            r++;
        }
   
    return result;
    }
}