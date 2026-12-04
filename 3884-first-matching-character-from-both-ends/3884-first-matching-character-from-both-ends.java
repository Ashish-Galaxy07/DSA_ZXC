class Solution {
    public int firstMatchingIndex(String s) {
        int n = s.length();
        char[] s1 = s.toCharArray();
        for(int i = 0; i < n; i++){
            if(s1[i]==s1[n-i-1]){
                return i;
            }
        }
        return -1;
    }
}