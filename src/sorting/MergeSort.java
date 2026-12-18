package sorting;

import java.util.Arrays;

/**
 * Uses 2 arrays for merging process.
 * See other code where a single array is used.
 *
 */
public class MergeSort {

	public static void main(String[] args) {

		int arr[] = { 138, 27, 43, 32, 900, 92, -1000000 };
		
		int left = 0 ;
		int right = arr.length - 1;
		mergeSort(arr,left,right);
		System.out.println(Arrays.toString(arr));
	}
	
	//left  = 0 ; right = 6
	public static void mergeSort(int arr[], int left , int right) {
		
		if(left < right) {
			int mid = left + (right-left)/2;
			mergeSort(arr, left, mid); //step 1
			mergeSort(arr,mid+1,right); //step 2
			merge(arr,left,mid,right); //step 3	
		}
			
	}
	
	public static void merge(int arr[] , int left , int mid , int right) {
		
		int length1 = mid-left +1;
		int length2 = right - mid;
		
		int arr1 [] = new int[length1];
		int arr2 [] = new int[length2];
		
		int z = 0;
		for(int i = left ; i<=mid; i++) {
			arr1[z] = arr[i];
			z++;
		}
		
		z=0;
		for(int i = mid + 1 ; i<=right ; i++) {
			arr2[z] = arr[i];
			z++;
		}
		
		int i = 0 ;
		int j = 0;
		
		int k = left;
		while(i < length1 && j < length2) {
			if(arr1[i] < arr2[j]) {
				arr[k] = arr1[i];
				k++;
				i++;
			}else {
				arr[k] = arr2[j];
				k++;
				j++;
			}
		}
		while(i < length1) {
			arr[k] = arr1[i];
			i++;
			k++;
		}
		
		while(j < length2) {
			arr[k] = arr2[j];
			j++;
			k++;
		}
		
	}
	
	
}
