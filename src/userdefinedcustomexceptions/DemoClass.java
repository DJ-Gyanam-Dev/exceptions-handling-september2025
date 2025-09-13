package userdefinedcustomexceptions;

//demo calss created
public class DemoClass {
    public static void main(String[] args) {
        try{
            String user =null;
            if(user==null){
                throw new UserNotFoundException("User not found!!!");
            }
        }catch (Exception e){
            System.out.println("Exception occurred : "+e.getMessage()+"----"+e.getClass());
        }
    }
}