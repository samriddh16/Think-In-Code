import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

// Here we learned a new technique of how to compare two strings (after doing some operations on them)
// by taking use of Map instead of iterating over each word and using two pointers kind of thing.
public class Hash1_VowelSpellchecker {
    public static void main(String[] args) {
        String[] wordlist = {"KiTe","kite","hare","Hare"};
        String[] queries = {"kite","Kite","KiTe","Hare","HARE","Hear","hear","keti","keet","keto"};
        String[] results = new String[queries.length];
        int k=0;
        Set<String> set = new HashSet<String>();
        for(int i=0 ; i<wordlist.length ; i++){
            set.add(wordlist[i]);
        }
        HashMap<String, String> map = new HashMap<>();
        for(int i=0 ; i<wordlist.length ; i++){
            String str = wordlist[i].toLowerCase();
            if(!map.containsKey(str)){
                map.put(str, wordlist[i]);
            }
        }
        HashMap<String, String> vowelcase = new HashMap<>();
        for(int i=0 ; i<wordlist.length ; i++){
            StringBuilder str = new StringBuilder(wordlist[i].toLowerCase());
            for(int index=0 ; index<str.length() ; index++){
                char ch = str.charAt(index);
                if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u'){
                    str.setCharAt(index, '*');
                }
            }
            if(!vowelcase.containsKey(str.toString())){
                vowelcase.put(String.valueOf(str), wordlist[i]);
            }
        }
        for(int i=0 ; i<queries.length ; i++){
            String str = queries[i];
            StringBuilder stb = new StringBuilder(str.toLowerCase());
            for(int index=0 ; index<stb.length() ; index++){
                char ch = stb.charAt(index);
                if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u'){
                    stb.setCharAt(index, '*');
                }
            }
            if(set.contains(str)){
                results[k] = str;
            }else if(map.containsKey(str.toLowerCase())){
                results[k] = map.get(str.toLowerCase());
            }else if(vowelcase.containsKey(stb.toString())){
                results[k] = vowelcase.get(stb.toString());
            }else
                results[k] = "";

            k++;
        }
        System.out.println(Arrays.toString(results));
    }
}
