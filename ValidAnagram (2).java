public class AnagramCheck {

public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()){
            return false;
        }

        int[] freqS=new int[26];
        int[] freqT=new int[26];

        for(int i=0;i<s.length();i++){
            freqS[s.charAt(i)-'a']+=1;
            freqT[t.charAt(i)-'a']+=1;
        }

        for(int i=0;i<26;i++){
            if(freqS[i] != freqT[i]){
                return false;
            }
        }
        return true;
    }
}