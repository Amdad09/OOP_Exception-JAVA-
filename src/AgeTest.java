
//custom Agenotvalid exception 
class AgeNotValidException extends RuntimeException{
    AgeNotValidException(String message) {
        super(message);
    }
}

public class AgeTest {
    public static void checkAge(int age) throws AgeNotValidException{
        if (age < 18) {
            throw new AgeNotValidException("Age must be 18 or over");
        } else {
            System.out.println("Access ");
        }
    }

    public static void main(String[] args) {
        try{
            checkAge(18);
        }catch(AgeNotValidException ex){
            System.out.println(ex.getMessage());
        }
    }
}