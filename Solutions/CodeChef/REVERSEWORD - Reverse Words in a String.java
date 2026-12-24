// Problem: REVERSEWORD - Reverse Words in a String
// Link: https://www.codechef.com/practice/course/strings-intermediate/STRINGSP02/problems/REVERSEWORD

public static String reverseWords(String s) {
    s=s.trim();
    String word[]=s.split("\\s+");
    StringBuilder a=new StringBuilder();
    for(int i=word.length-1;i>=0;i--){
        
        a.append(word[i]);
        a.append(" ");
    }
    return a.toString();
}
