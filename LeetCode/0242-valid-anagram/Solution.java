class Solution {
    public boolean isAnagram(String s, String t) {

        // FIRST CASE BOTH DOEST HAVE EQUAL LENGTH EDGE CASE 

        if(s.length() != t.length()) return false;

        int freqS [] = new int[26];
        int freqt [] = new int[26];

        for(int i = 0; i < s.length();i++){
            freqS[s.charAt(i) - 'a']++;
        }

        for(int i = 0; i < t.length();i++){
            freqt[t.charAt(i) - 'a']++;
        }

        for(int i = 0;i<26;i++){
         if(freqS[i] != freqt[i]) 
         {
            return false;
         }
        }

       return true;
        
    }
}