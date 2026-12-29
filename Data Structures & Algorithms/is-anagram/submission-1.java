class Solution {
    public boolean isAnagram(String s, String t) {
        int counts[] = new int[26];
        if (s.length() != t.length()) {
            return false;
        }
        for(int i=0; i<s.length(); i++){
            counts[s.charAt(i)-'a']++;
        }
        int countt[] = new int[26];
        for(int i=0; i<t.length(); i++){
            countt[t.charAt(i)-'a']++;
        }
        if(Arrays.toString(counts).equals(Arrays.toString(countt))){
            return true;
        }
        return false;
    }
}
