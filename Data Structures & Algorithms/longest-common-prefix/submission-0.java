class Solution {
    public String longestCommonPrefix(String[] strs) {
        int min = 0;
        for(int i=0;i<strs.length;i++){
            if(strs[i].length() < strs[min].length()){
                min = i;
            }
        }
        String s = strs[min];
        StringBuilder sb = new StringBuilder();
        
        for(int i=0;i<s.length();i++){
            boolean match = true;
            for(int j=0;j<strs.length;j++){
                if(s.charAt(i) != (strs[j].charAt(i))){
                    match = false;
                    break;
                }
            }
            if(match){
                sb.append(s.charAt(i));
            }
            else{
                break;
            }
        }

        return sb.toString();
    }
}