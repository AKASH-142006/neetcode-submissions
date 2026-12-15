
class Solution {
    public boolean isAnagram(String s, String t) {

        if (s.length() != t.length()) {
            return false;
        }
       HashMap<Character,Integer> sd=new HashMap<>();
       for(int i=0;i<s.length();i++){
        char c=s.charAt(i);
        sd.put(c,sd.getOrDefault(c,0)+1);
       }
       
       for(int i=0;i<t.length();i++){
        char ch=t.charAt(i);
        if(!sd.containsKey(ch)||sd.get(ch)==0)
        return false;

        sd.put(ch,sd.getOrDefault(ch,0)-1);
       }
       return true;
    }
}
