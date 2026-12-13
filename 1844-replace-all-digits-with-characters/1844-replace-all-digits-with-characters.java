class Solution {
    public String replaceDigits(String s) {
        char[] chars = s.toCharArray();
        for(int i=1; i<chars.length; i+=2){
            int a = s.charAt(i) - '0';
			char ch = (char)(chars[i - 1] + a);
            chars[i]= ch;
        }
        return new String(chars);
    }
}