class Solution {

    public String encode(List<String> strs) {
        // write your code here
        StringBuilder str = new StringBuilder();
        for(String s:strs){
            str.append(s.length());
            str.append("#");
            str.append(s);
        }
        return str.toString();
    }

    /*
     * @param str: A string
     * @return: decodes a single string to a list of strings
     */
    public List<String> decode(String str) {
        // write your code here
        ArrayList<String> list = new ArrayList<>();
        int i=0;
        while(i<str.length()){
            int j=i;
            while(str.charAt(j)!='#') j++;
            int len = Integer.parseInt(str.substring(i, j));
            list.add(str.substring(j+1,j+1+len));
            i=j+1+len;
        }
        return list;
    }
}
