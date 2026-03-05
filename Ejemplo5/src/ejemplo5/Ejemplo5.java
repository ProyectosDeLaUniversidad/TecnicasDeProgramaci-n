
package ejemplo5;

public class Ejemplo5 {
    public static void main(String[] args) {
        int num1 = 10, num2 = 20, num3 = 19, operacion1, operacion2;
        operacion1 = (num2/2);
        operacion1--;
        operacion2 = (num1 + operacion1) / num3;
        System.out.println(operacion2);
        
//Primero que todo encontramos que en la declaracion de las variables hay  2 (;)
//se debe eliminar el que esta despues del 20 ya que el (;) se coloca solo uno y solo al 
//final de las declaraciones. Ademas de eso se adicionó 2 variables más(ya que son necesarias 
//para que el codigo funcione y no presente errores). En la primera variable adicional se 
//le asignó la división. En la siguiente linea se realiza el posdecremento (--) teniendo 
//en cuanta la division ya realizada, ya que esa seria la forma correcta para disminuir la mitad de un 
//numero. Luego se toma la otra variable adicional para hacer la otra operación, teniendo en cuenta 
//que a num3 se le asignó el numero 19 (en este caso fue tomado al azar) ya que no se puede hacer 
//dicha asignacion realizada en el ejemplo y luego operarlo (para operarlo como esta en el ejemplo 
//debe ser de la  forma a+=b, a-=b, a*=b, etc.). Por ultimo se imprime por pantalla la operacion2 
// finalizando con un 1 como resultado de todo el proceso. 
    }
    
}
