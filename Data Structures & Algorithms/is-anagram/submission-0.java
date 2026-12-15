class Solution {
    public boolean isAnagram(String s, String t) {
       char[] a=s.toCharArray();
       char[] b=t.toCharArray();
       Arrays.sort(a);
       Arrays.sort(b);
       if(a.length!=b.length)
       return false;
       boolean flag=true;
       for(int i=0;i<s.length();i++){
        if(a[i]==b[i])
        flag=true;
        else
          return flag=false;
       }
       return flag;
    }
}
