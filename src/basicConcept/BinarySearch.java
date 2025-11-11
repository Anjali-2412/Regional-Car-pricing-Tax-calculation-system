package basicConcept;

public class BinarySearch {
	public static int binaraySearch(int[] arr, int target) {
		int start =0,end = arr.length-1;
		while(start<=end) {
			int mid = start + (end - start)/2;
			if(arr[mid] == target) {
				return mid;
			}
			else if(arr[mid]<target){
				start = mid+1;
			}
			else {
				end = mid-1;
			}
		}
		
		
		
		
		
		return -1;
	}
	public static void main(String[] args) {
		int[] arr = {1,2,4,6,8,10};
		int target=1;
		int res = binaraySearch(arr, target);
		System.out.println(res);
	}
}
