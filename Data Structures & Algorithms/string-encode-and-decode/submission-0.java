class Solution {

    public String encode(List<String> strs) {
        StringBuilder sb= new StringBuilder();

        for(String str:strs){
            sb.append(str.length()).append('#').append(str);
        }
        return sb.toString();
    }

    public List<String> decode(String str) {
        List<String> li = new ArrayList();
        int i=0;
        while (i<str.length()){
            int delimiter=str.indexOf('#',i);
            int length=Integer.parseInt(
                str.substring(i,delimiter)
            );
            int start=delimiter+1;
            String s= str.substring(start,start+length);
            li.add(s);
            i=start+length;

        }
        return li;
    }
}
