class Solution {
    public boolean isPalindrome(String s) {
        String c=s.toLowerCase();
    char[] ch=c.toCharArray();
    String st="";
    String fwd="";
   for(int i=ch.length-1;i>=0;i--){
    if((ch[i]>='a'&&ch[i]<='z') || (ch[i]>='0'&&ch[i]<='9'))
       st+=ch[i];
   }
   for(int i=0;i<ch.length;i++){
    if((ch[i]>='a'&&ch[i]<='z') || (ch[i]>='0'&&ch[i]<='9'))
       fwd+=ch[i];
   }
   
   if(fwd.equals(st))
     return true;
     return false;



    }
}
