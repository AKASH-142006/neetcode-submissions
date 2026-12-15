class Solution {

    public String encode(List<String> strs) {
     StringBuilder s=new StringBuilder();
     for(String st:strs){
     s.append(st.length());
     s.append('#');
     s.append(st);
     }
     return s.toString();
    }

    public List<String> decode(String str) {
        List<String> a=new ArrayList<>();
int i=0;
while(i<str.length()){
    int j=i;
    while(str.charAt(j)!='#')
    j++;
    int l=Integer.parseInt(str.substring(i,j));
     int start=j+1;
     a.add(str.substring(start,start+l));
     i=start+l;
}
    
    return a;
    }
}
