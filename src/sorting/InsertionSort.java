package sorting;

import java.util.Arrays;

public class InsertionSort {
	
	public static void main(String[] args) {
		
		int deck [] = {5,2,45,600,3,301};
		int n = deck.length;
		
		for(int cardIndex = 1; cardIndex < n ; cardIndex++ ) { //no of rounds
			int cardToPlace = deck[cardIndex];
			int position = cardIndex-1; //scan backwards
			while(position >=0 && deck[position] > cardToPlace)  {
				deck[position+1] = deck[position];  //keep shifting/copying
				position--; // go backwards
			}
			deck[position+1] = cardToPlace; //	
		}			
		System.out.println(Arrays.toString(deck));
	}

}
