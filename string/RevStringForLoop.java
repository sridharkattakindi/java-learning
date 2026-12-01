
public class RevStringForLoop {

    private String reverseString(String str){
        char[] chars = str.toCharArray();
        StringBuilder revStr = new StringBuilder();
        for (int i = chars.length -1; i > -1; i--) {
            revStr.append(chars[i]);
        }

        return revStr.toString();
    }

    public static void main(String[] args){
        String name = "Sridhar";
        RevStringForLoop reverseAString = new RevStringForLoop();
        String reversedName  = reverseAString.reverseString(name);
        System.out.println("Reversed name: " + reversedName);
    }
}
