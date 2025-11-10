import java.util.Arrays;

public class Main{
    public static void main(String[] args) {
   int[] array = {10,20,30,40,50,60,70,80,90,100,110,120,130,140,150};
   Arrays.sort(array);
   int target = 150;
   int result = interpolationSearch(array, target);
   if(result!=-1){
    System.out.println("Found at index: " + result);
    System.out.println("Target is : " + target);
   }
   else{
    System.out.println("Not found. ");
   }
}  public static int interpolationSearch(int[] array, int target){
    int low = 0;
    int high= array.length-1;
    while(low<=high && target >= array[low] && target <= array[high]){
        if(array[high] == array[low])
        break;
        int pos = low + ((target-array[low]) * (high-low))/(array[high] - array[low]);

        if(array[pos] == target){
            return pos;
        }
        if(array[pos]<target){
            low = pos+1;
        }
        else{
            high = pos-1;
        }
    }
     return -1;
  }
}