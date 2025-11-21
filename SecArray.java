public class SecArray{
    public static void main(String[] args){
        int[] arr={1,2,3,4,5};
        int largest=arr[0];
        int secondlargest=Integer.MIN_VALUE;
        for(int i=1;i<arr.length;i++){
            if(arr[i]>largest){
              
               secondlargest=largest;
               largest=arr[i];
            }
            else(arr[i] > secondlargest && arr[i]!=largest)
            {
                secondlargest=arr[i];

            }
        }
    System.out.println(""+largest);
    System.out.pritnln(""+secondlargest);

    }
}