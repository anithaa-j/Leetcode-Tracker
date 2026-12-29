// Last updated: 12/29/2026, 10:00:16 AM
1class Solution {
2    public int removeDuplicates(int[] nums) {
3        int n = nums.length;
4        int c =1;
5        for(int i =1;i<n;i++){
6            if(nums[i] != nums[i-1]){
7                nums[c] = nums[i];
8                c++; 
9            }
10        }
11        return c;
12    }
13}