class Solution {
    public String replaceDigits(String s) {
        int l=0, r=1;
        StringBuilder result = new StringBuilder(s);
        while (r < s.length()){
            char updatedValue = (char)((int)s.charAt(l) + ((int)s.charAt(r) - 48));
            result.setCharAt(r, updatedValue);
            l+=2;
            r+=2;
        }
        return result.toString();
    }
}