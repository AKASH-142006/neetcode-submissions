class Solution {

    public String encode(List<String> strs) {
    StringBuilder s=new StringBuilder();
     for(String sr:strs){
        s.append(sr.length());
        s.append('#');
        s.append(sr);

     }
     return s.toString();
    }

    public List<String> decode(String str) {
   int i=0;
   List<String> de=new ArrayList<>();
   while(i<str.length()){
    int j=i;
    while(str.charAt(j)!='#')
    j++;
   
   int l=Integer.parseInt(str.substring(i,j));
   int st=j+1;
  de.add(str.substring(st,st+l));
  i=st+l;
   }
   return de;
    }
}
