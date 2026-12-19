class Solution {
    public boolean isAnagram(String s, String t) {
        
    //     method 1 - 2 arrays and comparing and hash map
    //     if (s.length() != t.length()){
    //         return false;
    //     }

    //     int sFreq [] = new int[26];
    //     int tFreq [] = new int[26];

    //     for(int i =0 ;i < s.length();i++){
    //         char ch = s.charAt(i);
    //         sFreq[ch - 'a']++;
    //     }
      
    //     for(int i =0 ;i < t.length();i++){
    //         char ch = t.charAt(i);
    //         tFreq[ch - 'a']++;
    //     }
       
    //    for(int i =0 ;i < 26;i++){
    //         if(tFreq[i] != sFreq[i]){
    //             return false;
    //         }
    //     }
    //     return true;



    // solved using the 1 array frq hash map now lets rry 
    //  if (s.length() != t.length()){
    //          return false;
    //     }

    //     int Freq[] = new int[26];

    //     for(int i =0 ;i < s.length();i++){
    //          char ch = s.charAt(i);
    //          Freq[ch - 'a']++;
    //      }

    //       for(int i =0 ;i < t.length();i++){
    //          char ch = t.charAt(i);
    //          Freq[ch - 'a']--;
    //      }

    //      for(int i = 0 ; i<26;i++){
    //         if(Freq[i] != 0){
    //             return false;
    //         }
            
    //      }

    //       return true; 


    //now lets try usingthe hash map class in utility

    HashMap<Character, Integer> map = new HashMap<>();

    for(int i = 0;i<s.length();i++){
        char ch = s.charAt(i);
        if(map.containsKey(ch)){
            int value = map.get(ch);
            map.put(ch,++value);
        }
        else{
            map.put(ch,1);
        }
    }

    for(int i = 0;i<t.length();i++){
        char ch = t.charAt(i);
        if(map.containsKey(ch)){
            int value = map.get(ch);
            map.put(ch,--value);
            
        }
        else{
            return false;
        }
    }

   // iteration in hash map

   for(Map.Entry<Character , Integer> e : map.entrySet()){
    if(e.getValue() != 0)
    {
        return false;
    }
   }
return true;

    }
}