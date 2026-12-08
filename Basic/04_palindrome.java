class Solution {
    public boolean isPalindrome(int x) {
        if( x < 0){
            return false;
        }
        int n = x; // to store the original value of x
       int rev = 0;
       while(x != 0){
        rev = rev * 10 + (x  % 10);
        x = x / 10; //taking out the last element
       }
       if(rev == n) {
        return true;
       }
       return false;
    }
}


//(half approach)
public boolean palindrome(int x){
    if (x < 0 || (x % 10 == 0 && x != 0)) {
    return false;
}
    int n = x;
    int rev =0;
    while( x > rev){
        int ld = x % 10;
        rev = rev * 10+ ld;
        x = x/10;
    }
    if( x== rev/10 || x == rev){
        return true;
    }
    return false;
}
//palindrome cannot start with zero, but a number ending in zero would become one starting with zero when reversed.

