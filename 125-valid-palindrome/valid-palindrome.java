class Solution {
    public boolean isPalindrome(String s) {
        String lowerCaseS = s.toLowerCase();
        int i=0;
        int j=lowerCaseS.length()-1;
        while(i<j){
            int asciiOfI = (int) lowerCaseS.charAt(i);
            int asciiOfJ = (int) lowerCaseS.charAt(j);
            boolean isIAlphaNumeric = (asciiOfI>=97 && asciiOfI<=122) || (asciiOfI>=48 && asciiOfI<=57);
            boolean isJAlphaNumeric = (asciiOfJ>=97 && asciiOfJ<=122) || (asciiOfJ>=48 && asciiOfJ<=57);
            if(!isIAlphaNumeric){
                i++; continue;
            }else if(!isJAlphaNumeric){
                j--; continue;
            }else if(asciiOfI==asciiOfJ){ // alphanumeric
                i++; j--; continue;
            }else return false;
        }
        return true;
    }
}