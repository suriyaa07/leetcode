class Solution {
    public String replaceDigits(String s) {
        char[] arr = s.toCharArray();
        int n = arr.length;
        for(int i = 0;i<n-1;i+=2){
            char first = arr[i];
            char second = arr[i+1];
            int add = second - '0';
            char ans = solve(first,add);
            arr[i+1] = ans;
        }
        return new String(arr);
    }

    public static char solve(char a, int b){
            return (char)(a+b);
    }
}