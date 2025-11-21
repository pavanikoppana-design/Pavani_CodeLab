class Movie{
    String name;
    double rating;
    int year;

}
public class Main2{
    public static void main(String[] args){
        Movie m1=new Movie();
        m1.name="Bahubali";
        m1.rating=8.5;
        m1.year=2015;
        System.out.println(m1.name+"("+m1.year+")-Rating:"+m1.rating);
        
    }
}