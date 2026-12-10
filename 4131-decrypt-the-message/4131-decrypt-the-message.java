class Solution {
    public String decryptMessage(String s) {
            StringBuilder sb = new StringBuilder();
        int i = 0;

        while(i < s.length()){
            if(s.charAt(i) == ' '){
                sb.append(' ');
                i++;
                continue;
            }

            int start = i;

            while(i < s.length() && s.charAt(i) != '#'){
                i++;
            }

            String word = s.substring(start, i);
            i++;

            int val = 0;

            while(i < s.length() && Character.isDigit(s.charAt(i))){
                val = val * 10 + (s.charAt(i) - '0');
                i++;
            }

            int shift = val % 26;

            for(int j = 0; j < word.length(); j++){
                char ch = word.charAt(j);
                sb.append((char)('a' + (ch - 'a' - shift + 26) % 26));
            }
        }

        return sb.toString();
      
    }
}