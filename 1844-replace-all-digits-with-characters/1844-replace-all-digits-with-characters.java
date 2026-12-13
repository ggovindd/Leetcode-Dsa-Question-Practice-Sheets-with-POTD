class Solution {
    public String replaceDigits(String s) {
        
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i< s.length(); i++){
            
            if( i % 2 == 1){
                String st = sb.toString();
                int val =  st.charAt(st.length() - 1);
                
                 val += s.charAt(i) -'0';
                sb.append((char)val);
            } 
            else{
            sb.append(s.charAt(i));
        }
        } 
        return sb.toString();
    }
}