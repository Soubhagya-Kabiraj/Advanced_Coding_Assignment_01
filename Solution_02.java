package MyPackage;
import java.util.*;
import java.io.*;

public class Array_transformation {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        
        int n = Integer.parseInt(br.readLine().trim());
        StringTokenizer st = new StringTokenizer(br.readLine());
        long[] a = new long[n];
        for (int i = 0; i < n; i++) {
            a[i] = Long.parseLong(st.nextToken());
        }
        long k = Long.parseLong(br.readLine().trim());
        
        
        long r = a[0] % k;
        for (long x : a) {
            if (x % k != r) {
                System.out.println(-1);  
                return;
            }
        }
        
        
        long[] b = new long[n];
        for (int i = 0; i < n; i++) {
            b[i] = (a[i] - r) / k;
        }
        
        
        Arrays.sort(b);
        long median = b[n / 2];
        
        
        long totalOps = 0;
        for (long x : b) {
            totalOps += Math.abs(x - median);
        }
        
        System.out.println(totalOps);
    }
}

/** Input:
N = 5
A = [2, 4, 6, 8, 10]
K = 2 
 
r = 2 % 2 = 0
2  % 2 = 0 
4  % 2 = 0 
6  % 2 = 0 
8  % 2 = 0 
10 % 2 = 0 
All same → Possible!

|1-3| = 2  (2  → 6 takes 2 steps)
|2-3| = 1  (4  → 6 takes 1 step)
|3-3| = 0  (6  → 6 takes 0 steps)
|4-3| = 1  (8  → 6 takes 1 step)
|5-3| = 2  (10 → 6 takes 2 steps)
         ―――
Total =  6 
 **/
