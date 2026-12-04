class Solution {
    public int compress(char[] chars) {
        int n = chars.length;
        String s = "";
        int idx = 0;

        for (int i = 0; i < n; i++){
            char ch = chars[i];
            int count = 0;

            while (i<n && chars[i]==ch){
                count++;
                i++;
            }
            chars[idx++] = ch;

            if (count>1){
                String x = Integer.toString(count);
                for (int j = 0; j < x.length(); j++){
                    chars[idx++] = x.charAt(j);
                }
            }
            i--;
        }
        return idx;
    }
}