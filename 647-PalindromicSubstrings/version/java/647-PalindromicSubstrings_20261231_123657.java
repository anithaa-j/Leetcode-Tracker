// Last updated: 12/31/2026, 12:36:57 PM
1class Solution {
2    public int countSubstrings(String s) {
3        int n = s.length();
4        int count = 0;
5        for(int i =0;i<n;i++){
6            for(int j =i;j<n;j++){
7                String str = s.substring(i,j+1);
8                String rev = new StringBuilder(str).reverse().toString();
9                if(str.equals(rev)) count++;
10            }
11        }
12        return count;
13    }
14}