package sort;

public class quicksort {
	    public static void main(String[] args) {

	        int[] arr = {6, 3, 7, 1, 9, 4, 2};

	        int n = arr.length;

	        int[] low = new int[n];
	        int[] high = new int[n];

	        int top = -1;

	        low[++top] = 0;
	        high[top] = n - 1;

	        while (top >= 0) {

	            int l = low[top];
	            int h = high[top--];

	            int pivot = arr[h];
	            int i = l - 1;

	            for (int j = l; j < h; j++) {
	                if (arr[j] <= pivot) {
	                    i++;

	                    int temp = arr[i];
	                    arr[i] = arr[j];
	                    arr[j] = temp;
	                }
	            }

	            int temp = arr[i + 1];
	            arr[i + 1] = arr[h];
	            arr[h] = temp;

	            int p = i + 1;

	            if (p - 1 > l) {
	                low[++top] = l;
	                high[top] = p - 1;
	            }

	            if (p + 1 < h) {
	                low[++top] = p + 1;
	                high[top] = h;
	            }
	        }

	        System.out.print("Sorted Array: ");

	        for (int num : arr) {
	            System.out.print(num + " ");
	        }
	    }
	}

