class Solution {
    public int reverse(int x) {
     
     long rev = 0;
     while(x!= 0){
        int lastDigit = x % 10; //to get the last diggit only
        rev = rev * 10 + lastDigit;
        x=x/10; // to remove the last element
         if(rev>Integer.MAX_VALUE||rev<Integer.MIN_VALUE)return 0; //here we have use if to check if the rev is out of bound of the int
     }   
     return (int)rev;
    }
}

//here the time complexity is order of O(log N)

//to check the overflow and underflow

class Solution {
    public int reverse(int x) {
        int rev = 0;

        while (x != 0) {
            int lastDigit = x % 10;

            // Check for integer overflow before updating rev
            if (rev > Integer.MAX_VALUE / 10 ||
                (rev == Integer.MAX_VALUE / 10 && lastDigit > 7)) {
                return 0;
            }

            if (rev < Integer.MIN_VALUE / 10 ||
                (rev == Integer.MIN_VALUE / 10 && lastDigit < -8)) {
                return 0;
            }

            rev = rev * 10 + lastDigit;
            x = x / 10;
        }

        return rev;
    }
}

Why check 7 and -8?
- Maximum integer: 2147483647 → last digit is 7.
- Minimum integer: -2147483648 → last digit is -8.
