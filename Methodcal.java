class Calculator{
    int add(int a,int b){
    return a+b;
    }
    int sub(int a,int b){
    return a-b;
    }
    int mul(int a, int b){
    return a*b;
    }
    int div(int a,int b){
    return a/b;
    }
}
    public class Methodcal{
        public static void main(String[] args){
            Calculator c=new Calculator();
            System.out.println("add:"+c.add(5,3));
            System.out.println("Sub:"+c.sub(5,3));
            System.out.println("Mul:"+c.mul(5,3));
            System.out.println("div:"+c.div(5,3));

        }
    }