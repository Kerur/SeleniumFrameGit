package StringPrograms;

import java.util.Arrays;

public class SecondLargestNumber {
	
	public static int getSecondLargestNum(int[] arr) {
		int arrLength = arr.length;
		//sorting non decending order
		Arrays.sort(arr);
		for(int i=arrLength-2 ; i>0;i++)
		{
			if(arr[i]!=arr[arrLength-1])
			{
				return arr[i];
			}
		}
		return -1;
		
	} 
//	
	

//	public static void main(String[] args) {
//		
//		int[] arr ={ 12, 35, 1, 10, 34, 1 };
		//System.out.println(getSecondLargestNum(arr));
////		int max = Arrays.stream(arr).max().orElseThrow();
////		System.out.println(max);
////		
////		Integer secondLargestNum = Arrays.stream(arr).filter(n->n!=max).max().orElseThrow();
//		//System.out.println(secondLargestNum);
//		
//
//	}
	
	public static void main(String[] args){
        int[] arr ={ 12, 35, 1, 10, 34, 1 };//{1,1,10,12,34,35}
        int arrlength = arr.length;
        System.out.println("array length : " + arrlength);
        //find second largest num
        Arrays.sort(arr);
        int largest = arrlength-1;
        int secondLargest =0;
        //System.out.println(arr);
        for(int i=arr.length-2;i>0;i--){
            if(arr[i]!=arr[arrlength-1]){
                 secondLargest= arr[i];
                 break;
            }
           
        }
        System.out.println("SecondLergest number : " + secondLargest);
    }
}

}
