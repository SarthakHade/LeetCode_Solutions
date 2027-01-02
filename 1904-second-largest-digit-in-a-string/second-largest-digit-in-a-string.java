class Solution {
    public int secondHighest(String s) {
        int max = -1;
        int secmax = -1;

        for(char c : s.toCharArray()){
            if(Character.isDigit(c)){
                int d = c - '0';
                if(d>max) {
                    secmax = max;
                    max = d;
                }
                else if(d<max && d>secmax) secmax = d;

            }
        }
        return secmax;
    }
}