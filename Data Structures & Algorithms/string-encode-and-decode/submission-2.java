class Solution {

    public String encode(List<String> strs) {
       StringBuilder sb = new StringBuilder();
       for(String s:strs){
        sb.append(s.length());
        sb.append("#");
        sb.append(s);
       }
       return sb.toString();
    }

    
    public List<String> decode(String str) {
        ArrayList<String> res = new ArrayList<>();
        int start=0;
        int n=str.length();
        while(start<n){
            int symbol=str.indexOf('#',start);
            int len = Integer.parseInt(str.substring(start,symbol));
            int stringStartIndex=symbol+1;
            int stringEndIndex=stringStartIndex+len;
            res.add(str.substring(stringStartIndex,stringEndIndex));
            start=stringEndIndex;
        }
        return res;
    }
}
