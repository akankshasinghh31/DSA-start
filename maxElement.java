//max element of the array
public class maxElement {
    public static void main(String[] args){
        int[] arr={106,4,509,9,80,67,45};
        int max = arr[0];
        for (int i=1 ; i<arr.length ; i++){
            if(arr[i]>max){
                max = arr[i];
            }
        }
        System.out.println("maximum=" + max);
    }
}