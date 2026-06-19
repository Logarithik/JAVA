public class array {
    public static void main(String[] args) {
        int[] arr = {10,20,60,15,100};
        int max=arr[0];

        for(int i=1;i<arr.length;i++){
            if(max<arr[i]){
                max=arr[i];
            }            
        }
         int secondLargest = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] != max && arr[i] > secondLargest) {
                secondLargest = arr[i];
            }
        }
        System.out.println(secondLargest);   
    }
    
}
