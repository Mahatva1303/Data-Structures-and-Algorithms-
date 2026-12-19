class Solution {
    public boolean isPrefixString(String s, String[] words) {
//         String sentence = "";
//         for(int i = 0;i < words.length;i++){
//              sentence = sentence+words[i];
//             if(s.compareTo(sentence) == 0){
//                 return true;
//             }
//         }
//         return false;
//     }
// }

StringBuilder sb = new StringBuilder();
for(String word : words){
    sb.append(word);
    if(sb.length() ==  s.length()){
        return sb.toString().equals(s);
    }
    if(sb.length() > s.length()){
        return false;
    }
}
return false;
    }
    }