package withexceptionhandling;

//use of throw
public class ThrowExample {
    public static void main(String[] args) {
        try{
            int a=20;
            if(a==10){
                System.out.println("a is : "+a);
            }
            if(a==20){
                // some lines add
                throw new Exception("a is 20 and user is throwing the exception");
            }
//            String customerInDatabase = findCustomer();
//            if(customerInDatabase==null){
//                throw new CustomerNotFoundException("There is no customer with this name");
//            }
        } catch (Exception e){
            System.out.println("Exception occured : "+e.getMessage()+"----"+e.getClass());
        }
    }
}