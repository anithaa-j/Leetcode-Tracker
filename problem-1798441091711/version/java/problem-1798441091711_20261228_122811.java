// Last updated: 12/28/2026, 12:28:11 PM
1class Solution {
2    public int arraySign(int[] nums) {
3        int n = nums.length;
4        int pro =1;
5        for(int i =0;i<n;i++){
6            if(nums[i] == 0) return 0;
7            if(nums[i]<0){
8                pro*= -1; 
9            }
10        }
11        if(pro>0) return 1;
12        else return -1;
13    }
14}