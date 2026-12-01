
import java.util.*;
class ReverseAString {
    private String reverseString(String str){
        StringBuffer stringBuffer = new StringBuffer(str);
        return stringBuffer.reverse().toString();
    }

    public static void main(String[] args){
        String name = "Sridhar";
        ReverseAString reverseAString = new ReverseAString();
        String reversedName  = reverseAString.reverseString(name);
        System.out.println("Reversed name: " + reversedName);
    }

}