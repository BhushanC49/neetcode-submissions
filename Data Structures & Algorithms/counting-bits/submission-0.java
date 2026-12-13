class Solution {
    public int[] countBits(int n) {

        int[] arr = new int[n+1];

        arr[0] = 0;

        for(int i = 1; i <= n; i++) {

            int counter = 0;
            int num = i;
             
             while(num != 0){
                num = num & (num - 1);
                counter++;
             }

             arr[i] = counter;
        }
        return arr;
    }
}
