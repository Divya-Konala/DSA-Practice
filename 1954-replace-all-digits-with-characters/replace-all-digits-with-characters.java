class Solution {
    public String replaceDigits(String s) {
        char[] output = s.toCharArray();
        int prevCharAscii = 97;
        for(int i=0;i<output.length;i++){
            int asciiOfCh = (int)output[i];
            if(asciiOfCh>=48 && asciiOfCh<=57){
                output[i] = (char)(prevCharAscii + asciiOfCh-48);
            }
            prevCharAscii = asciiOfCh;
        }
        return new String(output);
    }
}