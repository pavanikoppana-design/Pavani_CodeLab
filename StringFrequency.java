public class StringFrequency{
    public static void main(String[] args){
       String str = "Java";
int[] freq = new int[256];

for (int i = 0; i < str.length(); i++) {
    char ch = str.charAt(i);     // take character
    freq[ch]++;   
    }
    System.out.println("character sequence:");
    for(int i=0;i<freq.length;i++){
        if(freq[i]>0){
            System.out.println((char)i+"->"+freq[i]);
        }
    }

    }
}            
