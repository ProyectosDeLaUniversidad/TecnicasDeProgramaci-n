
package ejercicio3;

public class Ejercicio3 {
    public static void main(String[] args) {
        String s1 = "huber";
        char[] charArray = new char[s1.length()];
        for (int i = s1.length() -1; i >= 0; i--) {
            charArray[i] = s1.charAt(i);
            System.out.print(charArray[i]);
        }
        System.out.println("");
    }
    
}
