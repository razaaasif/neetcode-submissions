class Solution {

    public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();
        int len = strs.size();
        sb.append(len).append('#');
        for(String s : strs ){
            sb.append(s.length()).append('#').append(s);
        }
        return sb.toString();
    }

    public List<String> decode(String str) {
        int hashIdx = str.indexOf('#');
        int len = Integer.parseInt(str.substring(0,hashIdx));
        List<String> decodedList = new ArrayList<>(len);
        for(int i = 0; i < len; i++){
            int newIdx = str.indexOf('#', hashIdx + 1);
            int size = Integer.parseInt(str.substring(hashIdx + 1, newIdx ));
            decodedList.add(str.substring(newIdx + 1, newIdx+size+1));
            hashIdx = newIdx + size;
        }
        return decodedList;
    }
}
