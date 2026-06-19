package sort;
public class mergesort {
    public static void main(String[] args) {

        int[] arr = {1, 3, 6, 7, 9};
        int[] brr = {2, 4, 6, 8, 10};

        int al = arr.length;
        int bl = brr.length;

        int[] crr = new int[al + bl];

        int i = 0, j = 0, k = 0;

        while (i < al && j < bl) {
            if (arr[i] < brr[j]) {
                crr[k] = arr[i];
                i++;
                k++;
            } else {
                crr[k] = brr[j];
                j++;
                k++;
            }
        }

        while (i < al) {
            crr[k] = arr[i];
            i++;
            k++;
        }

        while (j < bl) {
            crr[k] = brr[j];
            j++;
            k++;
        }

        for (int num : crr) {
            System.out.print(num + " ");
        }
    }
}