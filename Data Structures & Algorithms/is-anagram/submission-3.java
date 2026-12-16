
class Solution {
    public boolean isAnagram(String s, String t) {
    if(s.length()!=t.length()){
        return false;
    }
    char[] a=s.toCharArray();
    char[] b=t.toCharArray();
    HashMap<Character,Integer> map=new HashMap<>();
    for(int i=0;i<a.length;i++){
        char cc=s.charAt(i);
       map.put(cc,map.getOrDefault(cc,0)+1);
    }
    for(int i=0;i<t.length();i++){
        char tt=t.charAt(i);
        if(!map.containsKey(tt)||map.get(tt)==0)
        return false;

        map.put(tt,map.getOrDefault(tt,0)-1);
    }
    return true;
        
    }
}
