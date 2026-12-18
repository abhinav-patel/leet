//{ Driver Code Starts
//Initial Template for Java

import java.io.*;
import java.util.*;

class Array {
    public static void main (String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int testcases = Integer.parseInt(br.readLine());
        while(testcases-- > 0){
            String line = br.readLine();
            String[] element = line.trim().split("\\s+");
            int sizeOfArray = Integer.parseInt(element[0]);
            int arr [] = new int[sizeOfArray];
            line = br.readLine();
            String[] elements = line.trim().split("\\s+");
            for(int i = 0;i<sizeOfArray;i++) arr[i] = Integer.parseInt(elements[i]);
            Solution obj = new Solution();
            long res = obj.sumXOR(arr, sizeOfArray);
            System.out.println(res);
        }
    }
}
// } Driver Code Ends

class Solution{
    public long sumXOR (int arr[], int n) {
        long ans=0;
        for(int i=0;i<32;i++) {
            int ones=0;
            for(int x:arr) {
                if((x&(1<<i))!=0) ones++;
            }
            ans+=(((long)ones*(n-ones))*(1<<i));
        }
        return ans;
    }
}