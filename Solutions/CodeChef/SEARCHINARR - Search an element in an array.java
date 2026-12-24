// Problem: SEARCHINARR - Search an element in an array
// Link: https://www.codechef.com/practice/course/arrays/ARRAYS/problems/SEARCHINARR

public static String solve(int N, int X, int[] A) {
    for(int i=0;i<N;i++){
        if(X==A[i]){
            return "YES";
        }
    }
    return "NO";
        
}
