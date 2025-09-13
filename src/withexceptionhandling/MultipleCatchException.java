package withexceptionhandling;

//multiple catch exceptions
public class MultipleCatchException {
    public static void main(String[] args) {
        int a =10;
        int b=10;
        int res =0;
        try{
            res=a/b;
            String msg1 = "hi hello";
            String msg2 = null;
            System.out.println("msg1 length is : "+msg1.length());
            System.out.println("msg2 length is : "+msg2.length());
        }
        catch (ArithmeticException e1){
            System.out.println("Exception occurred : "+e1.getMessage()+"---"+e1.getClass());
        } catch (NullPointerException e2){
            System.out.println("Exception occurred : "+e2.getMessage()+"---"+e2.getClass());
        }
// some lines add
    }
}