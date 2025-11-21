public class sortedArray{
    public static void main(String args[]){
        int[] arr={1,2,3,4,5};
            boolean issorted=true;
            for(int i=1;i<arr.length-1;i++){
                if(arr[i]>arr[i+1]){
                    issorted=false;
                    break;
                }
            }
            if(issorted){
                System.out.println("Array is sorted");

            }else{
                System.out.println("Array is not Sorted");
            }
            
        }
    }
