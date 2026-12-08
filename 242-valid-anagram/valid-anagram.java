class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()) return false;
        HashMap<Character, Integer> map = new HashMap<>();
        for(int i=0;i<s.length();i++){
            char sChar = s.charAt(i);
            int sCharFreq = map.getOrDefault(sChar,0);
            map.put(sChar, sCharFreq+1);

            char tChar = t.charAt(i);
            int tCharFreq = map.getOrDefault(tChar,0);
            map.put(tChar, tCharFreq-1);
        }
        for(int count:map.values()){
            if(count!=0) return false;
        }
        return true;
    }
}