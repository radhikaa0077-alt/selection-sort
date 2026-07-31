public class selectionsort
  {
    public static void main(string[]args){
      int[]arr = {5,-2,6,7,2,0,7,2};
      int n = arr.length;
      for (int i=0; i<n-1; i++){
        int min = Integer. MAX_VALUE;
         mindex = -1;
        for(int j=i;  j<n; j++){
          if(arr[j]<min){
            min =arr[j];
            mindex =j;
          }
        }
        int temp=arr[i];
        arr[i]=arr[mindex];
        arr[mindex] = temp;
      }
