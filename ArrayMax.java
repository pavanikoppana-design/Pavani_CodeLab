public class ArrayMax{
    public static void main(String[] args)
{
    int[] arr={10,20,50,70,100};
    int max=0;
    for(int i=1;i<arr.length;i++){
        if(arr[i]>max){
            max=arr[i];
        }
         }
         System.out.println("MAxium element is:"+max);
    }
}