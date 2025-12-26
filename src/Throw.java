public class Throw {
    public static void checkAge(int age) throws IllegalArgumentException {
        if (age < 18) {
            throw new IllegalArgumentException("Age must be 18 or above");
        } else {
            System.out.println("Access graunted");
        }
    }

    public static void main(String[] args) {
        try{
            checkAge(14);
        }catch(IllegalArgumentException ex){
            System.out.println("Access denied: "+ex.getMessage());
        }
    }
}