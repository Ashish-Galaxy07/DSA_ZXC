class Solution {
    public int minBitFlips(int start, int goal) {

        //hint the xor of start and goal gives the number of 1's in num
        int num = start^goal; 
        int count = 0;

        while(num>0){ //we can also use modulus method to count no of 1's here 
            if((num & 1)==1){
                count++;
            }
            num = num>>1;
        }
        return count;
    }
}