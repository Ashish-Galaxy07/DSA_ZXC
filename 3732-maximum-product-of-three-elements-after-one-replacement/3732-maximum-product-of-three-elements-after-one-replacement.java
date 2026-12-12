class Solution {
    public long maxProduct(int[] nums) {
        int n = nums.length;
        int[] a = sortAbs(nums);
        long ans = 100000L*a[n-1]*a[n-2];
        return ans;
    }
    public int[] sortAbs(int[] nums){
        int[] arr = new int[nums.length];
        for(int i=0; i<nums.length; i++){
            arr[i] = Math.abs(nums[i]);
        }
        Arrays.sort(arr);
        return arr;
    }
}