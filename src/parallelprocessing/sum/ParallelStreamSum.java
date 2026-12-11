package parallelprocessing.sum;

import java.util.Arrays;

public class ParallelStreamSum {
	
	public static void main(String[] args) {
		
		int[] nums = new int[10_000_000];
		Arrays.fill(nums,3);
		
		int num;
		int total = Arrays.stream(nums).parallel().
		filter(nums -> num % 2==0).sum();

		System.out.println(total);
				
		Arrays.stream(nums).parallel().sum();
		System.out.println(total);
		
	}

}
