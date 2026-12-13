class Solution {
    public String replaceDigits(String s) {
        char[] output = new char[s.length()];
        int prevCharAscii = 97;
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            int asciiValue = (int)ch;
            if(asciiValue>=97 && asciiValue<=122){
                output[i] = ch;
                prevCharAscii=asciiValue;
            }else if(asciiValue>=48 && asciiValue<=57){
                char newChar = (char)(prevCharAscii + asciiValue - 48);
                output[i] = newChar;
            }
        }
        return new String(output);
    }
}