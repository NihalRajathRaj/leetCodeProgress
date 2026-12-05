class Solution {
    public String toLowerCase(String s) {
        int i = 0;
        StringBuilder S = new StringBuilder(s);
        while (i < s.length()){
            int ascii = (int) S.charAt(i);
            if (65 <= ascii && ascii <= 90){
                ascii = ascii + 32;
                S.setCharAt(i ,(char)ascii); 
            }
            i++;
        }
        return S.toString();
    }
}