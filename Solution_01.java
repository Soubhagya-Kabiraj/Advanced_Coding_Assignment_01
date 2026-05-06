package MyPackage;
import java.util.*;

public class Cyclic_substring_maxsum {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the String:");
		String s = sc.next();
		int n = s.length();
		
		// Double the String for Cyclic substring 
		String t = s + s;
		
		int[] arr = new int[26];
		long currentSum = 0;
		long maxSum = 0;
		int left = 0;
		for(int right = 0 ; right< t.length();right++) {
			if(right - left >=n) {
				int lc=t.charAt(left)-'a';
				arr[lc]--;
				currentSum -= (lc+1);
				left ++;
			}
			int rc = t.charAt(right)-'a';
			while(arr[rc]>0) {
				int lc = t.charAt(left) - 'a';
				arr[lc]--;
				currentSum = currentSum-(lc+1);
				left++;
			}
			arr[rc]++;
			currentSum += (rc+1);
			maxSum = Math.max(maxSum, currentSum);
			
		}
		System.out.println(maxSum);
	}

}

// Output : 
// Enter the String : abc
// Sum : 6
