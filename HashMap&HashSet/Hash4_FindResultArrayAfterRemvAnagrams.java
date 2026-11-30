import java.util.*;

// Remember one thing not to use for checking Anagrams as they cannot hold duplicate values so it can fail in
// some cases. So we can use an Array of length 26 as it is given the characters ae in lower case.
public class Hash4_FindResultArrayAfterRemvAnagrams {
    public static boolean isAnagram(String a, String b) {
        if (a.length() != b.length()) return false;
        int[] counts = new int[26];
        for (int i = 0; i < a.length(); i++) {
            counts[a.charAt(i) - 'a']++;
        }
        for (int i = 0; i < b.length(); i++) {
            counts[b.charAt(i) - 'a']--;
        }
        for(int i = 0; i < 26; i++) {
            if (counts[i] != 0) return false;
        }
        return true;
    }
    public static void main(String[] args) {
        String[] words = {"abbb","aaab"};
        List<String> result = new ArrayList<>();
        result.add(words[0]);
        for(int i = 1; i < words.length; i++){
            boolean found = isAnagram(result.getLast(),words[i]);
            if(!found){
                result.add(words[i]);
            }
        }
        System.out.println(result);
    }
}
