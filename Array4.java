public class Array4{
    public static void main(String[] args){
        int[] arr={1,2,3,4};
        int search=4;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==search){
                System.out.println("Found at index: " +i);
            }
        
        }
    }
}