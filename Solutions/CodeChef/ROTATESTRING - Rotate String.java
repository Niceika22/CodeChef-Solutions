// Problem: ROTATESTRING - Rotate String
// Link: https://www.codechef.com/practice/course/strings-intermediate/STRINGSP02/problems/ROTATESTRING

public static boolean canRotate(String s, String goal) {
    if(s.length()!=goal.length()){
        return false;
    }
    char a[]=s.toCharArray();
    int n=a.length;
    
    
    for(int i=0;i<n;i++){
        char temp=a[0];
        for(int j=0;j<n-1;j++){
            a[j]=a[j+1];
            
        }
        a[n-1]=temp;
        StringBuilder g=new StringBuilder();
        for(int k=0;k<n;k++){
        g.append(a[k]);
    }
    if(g.toString().equals(goal)){
        return true;
    }
    }
    return s.equals(goal);
    
}
