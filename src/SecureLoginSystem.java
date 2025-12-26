import java.io.IOException;

class InvalidUserNameException extends IOException {
    InvalidUserNameException(String message) {
        super(message);
    };
}

 class InvalidPasswordException extends RuntimeException{
     InvalidPasswordException(String message) {
         super(message);
    }
}


public class SecureLoginSystem {
    static void login(String username, String password) throws InvalidUserNameException {
        if (username == null || username.equals("")) {
            throw new InvalidUserNameException("Username cannot be empty");
        } else if (password.length() < 6) {
            throw new InvalidPasswordException("Password must be 6 char or over");
        } else {
            System.out.println("Login successfull");
        }
    }

    public static void main(String[] args) {
        try {
            login("", "123");
        }
        catch (InvalidUserNameException ex) {
            System.out.println(ex.getMessage());
        } 
        catch(InvalidPasswordException ex){
            System.out.println(ex.getMessage());
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
        } finally {
            System.out.println("Login attempt finished");
        }
    }
}
