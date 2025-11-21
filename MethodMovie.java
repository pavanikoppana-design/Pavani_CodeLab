class Movie{
    String title;
    double rating;

    Movie(String t,double r){
        title=t;
        rating=r;
    }
    boolean isHit(){
         return rating >= 7.0;

        }
    
    }

    public class MethodMovie{
        public static void main(String[] args){
            Movie m=new Movie("RRR",8.0);
           System.out.println(m.title+"is hit?"+m.isHit());
        }
    }