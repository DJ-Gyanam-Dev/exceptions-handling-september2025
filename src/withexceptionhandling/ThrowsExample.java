package withexceptionhandling;

//use of throws
public class ThrowsExample {

    public static void demo() throws InterruptedException, IllegalAccessException {
        int a=20;
        if(a==10){
            throw new ArithmeticException("a is 10 and it is unchecked exception");
        }
        if(a==20){
            throw new InterruptedException("a is 20 and it is checked exception");
        }
        if(a==30){
            throw new NullPointerException("a is 30 and it is unchecked exception");
        }
        if(a==40){
            throw new IllegalAccessException("a is 20 and it is checked exception");
        }else{
            System.out.println("a is :"+a);
        }
    }

    public static void main(String[] args) {
        try{
            ThrowsExample.demo();
        } catch (Exception e){
            System.out.println("exception occurred : "+e.getMessage()+"----"+e.getClass());
        }
    }
}