class Solution {

    public String encode(List<String> strs) {
        StringBuilder enc = new StringBuilder();
        for(String s : strs){
            enc.append('#');    //.append(#) doesn't works we need to append '#'
            enc.append(s.length());
            enc.append('@'); 
            enc.append(s);
        }
        return enc.toString();
    }

    public List<String> decode(String str) {
        List<String> dec = new ArrayList<String>();
        int len=0;
        int i=0;
        int j=0;
        while(i<str.length()){
            if(str.charAt(i)=='#'){
                j=i+1;
                String l;
                while(str.charAt(j)!='@'){
                    j++;
                }
                l = str.substring(i+1, j);
                len = Integer.parseInt(l);
                dec.add(str.substring(j+1,j+1+len));
                i=j+1+len;
            }
            else{
                i++;
            }
        }
        return dec;
    }
}
