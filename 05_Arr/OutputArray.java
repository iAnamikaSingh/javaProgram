import java.util.Arrays;
public class OutputArray {
    public static void main(String[] args){
        int arr[] = {1, 2, 3, 5, 8};

        //To print using loops
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();

        //To print using Arrays class 
        System.out.println(Arrays.toString(arr));

        //Another method to print
        for(int el : arr){ //here el means each element of the array 
            System.out.print(el + " ");
        }

    }
    
}
