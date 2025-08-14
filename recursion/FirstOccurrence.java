public class FirstOccurrence{

    public static int FirstOccurrence(int[] arr, int target, int i){
        if(i == arr.length){
            return -1;
        }
        if(arr[i] == target){
            return i;
        }
        return FirstOccurrence(arr, target, i+1);
        
    }

    public static void main(String[] args){
        int[] arr = {1,2,3,4,5,6,7,8,9,10,1,2,3,4,5,6,7,8,9,10};
        int target = 5;
        System.out.println(FirstOccurrence(arr, target, 0));

    }
}