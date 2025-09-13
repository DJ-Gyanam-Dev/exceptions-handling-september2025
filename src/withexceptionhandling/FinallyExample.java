package withexceptionhandling;

//use of final keyword
public class FinallyExample {
    public static void main(String[] args) {
        int a=10;
        int b=0;
        int res=0;
        try{
            // some lines add
            System.out.println("inside try block before exception occurs");
            res=a/b;
            System.out.println("after exception occurs");
        } catch (Exception e) {
            System.out.println("Exception occurred : "+e.getMessage()+"---"+e.getClass());
        }
        // some lines add
        finally {
            System.out.println("a is : " + a);
            System.out.println("b is : " + b);
            System.out.println("res is : " + res);
            System.out.println("Finally always runs!!!");
        }
    }
}