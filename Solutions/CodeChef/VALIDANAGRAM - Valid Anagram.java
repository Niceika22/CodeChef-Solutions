// Problem: VALIDANAGRAM - Valid Anagram
// Link: https://www.codechef.com/practice/course/strings/STRINGS/problems/VALIDANAGRAM

public static boolean isAnagram(String s, String t) {
    char a[]=s.toCharArray();
    char b[]=t.toCharArray();
    Arrays.sort(a);
    Arrays.sort(b);
    //arrays.equals(a,b);
    if(Arrays.equals(a,b)){
        return true;
    }else{
        return false;
    }
}
