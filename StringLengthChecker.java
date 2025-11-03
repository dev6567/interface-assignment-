import java.util.function.Function;

public class StringLengthChecker {
    public static void main(String[] args) {
        Function<String, Integer> getLength = msg -> msg.length();
        
        String message = "Hello Functional Interface!";
        System.out.println("Length: " + getLength.apply(message));
    }
}
