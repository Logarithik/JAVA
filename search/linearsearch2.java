package search;

public class linearsearch2 {
public static void main(String[] args) {
	int arr[][]= {{2,3,4},
			{5,6,7},
			{8,9,11}};
	
	int target=5;
	
	for(int i=0;i<arr.length;i++) {
		for(int j=0;j<arr[i].length;j++) {
			if(arr[i][j]==target) {
				System.out.println("Found at :("+i+","+j+")");
				return;
			}
		}
	}
System.out.println("Not found");
}
}
