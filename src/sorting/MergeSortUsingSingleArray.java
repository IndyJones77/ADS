package sorting;

import java.util.Arrays;

/**
 * Uses a single array to merge elements.
 *
 *
 */
public class MergeSortUsingSingleArray {
	
	public static void main(String[] args) {
		
		int arr [] = {138,27,43,3,9,82,10};
		int temp [] = new int[arr.length];
		mergeSort(arr, 0 , arr.length - 1 , temp );

		System.out.println(Arrays.toString(arr));
	}
	
	public static void mergeSort(int arr[], int left , int right,  int []temp) {
		
		if(left < right) {
			int mid = left + (right - left )/2;
			mergeSort(arr,left,mid,temp); //left side
			mergeSort(arr,mid+1,right,temp); //right side
			mergeArrays(arr,left,mid,right,temp);
		}
	}
	
	public static void mergeArrays(int arr[] , int left , int mid , int right , int temp[]) {
		//Uses 1 array for merging.
		
		for(int i = left ; i <= mid; i ++) {
			temp[i] = arr[i];
		}
		for(int j = mid+1 ; j <=right ; j++) {
			temp[j] = arr[j];
		}
		
		int i = left ;
		int j = mid+1;
		int k = left;
		
		while( i <= mid && j <= right ) {
			if(temp[i] < temp[j]) {
				arr[k] = temp[i];
				k++;
				i++;
			}else {
				arr[k] = temp[j];
				k++;
				j++;
			}
		}
		
		while( i <= mid) {
			arr[k] = temp[i];
			i++;
			k++;
		}
		while(j <= right) {
			arr[k] =temp[j];
			j++;
			k++;
		}		
	}

}
