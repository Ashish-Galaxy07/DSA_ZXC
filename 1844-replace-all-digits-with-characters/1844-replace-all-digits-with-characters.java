class Solution {
    public String replaceDigits(String s) {
        String t = "";
        for(int i=0; i<s.length(); i++){
            if(i%2 == 0){
                t+=s.charAt(i);
            }
            else{
                t+=shift(s.charAt(i-1), s.charAt(i)-'0');
            }
        }
        return t;
    }
    public char shift(char c, int x){
        return (char)(c+x);
    }
}