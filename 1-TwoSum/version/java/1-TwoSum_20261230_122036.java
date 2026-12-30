// Last updated: 12/30/2026, 12:20:36 PM
1class Solution {
2    public int[] twoSum(int[] nums, int target) {
3        int n = nums.length;
4        List<Integer> indi = new ArrayList<>();
5        for(int i =0;i<n-1;i++){
6            for(int j =i+1;j<n;j++){
7                if(nums[i]+nums[j] == target){
8                    indi.add(i);
9                    return new int[]{i,j};
10                }
11            }
12        }
13        return new int[]{};
14    }
15}