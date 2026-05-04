import java.util.*;
class Linear_Binary_Search{
	public static void linearSearch() {
		int [] nums = {2,4,6,8,10,12,14};
		int target = 8;
		int temp=0;
		int index=0;
		int steps=0;
		for(int i=0; i<nums.length; i++) {
			steps++;
			if(nums[i]==target) {
				temp++;
				index=i;			
				}
		}
		if(temp==0) {
			System.out.println("Number NOT FOUND!!!");
		}else {
			System.out.println("Number found at index: "+ index);
			System.out.println("Number of Steps: "+ steps);
		}
	}
	public static void binarySearch() {
		int [] nums = {2,4,6,8,10,12,14};
		int target =6;
		int left= 0;
		int right= nums.length-1;
		while(left<=right) {
			int mid = (left+right)/2;
			if(nums[mid]==target) {
				System.out.println("Element found at index: "+ mid);
				break;
			}else if(nums[mid]< target){
				mid = left+1;
			}else {
				mid= right-1;
			}
		}
	}
}
public class Searching_In_Java {
	public static void main(String[] args) {
		//Linear_Binary_Search.linearSearch();
		//Linear_Binary_Search.binarySearch();
		int [] arr = {2,4,6,8,10,12,14,16};
		int target = 120;
		int result = Arrays.binarySearch(arr, target);
		if(result< 0) {
			System.out.println("Number NOT FOUND!!!");
		}else {
			System.out.println("Number found at Index: "+ result);
		}
		
	}
}
