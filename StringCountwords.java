public class StringCountwords{
    public static void main(String[] args)
{
    String str="Melow is my Love";
    String[] words=str.trim().split("\\s+");
    System.out.println("CountWords:"+ words.length);

}}