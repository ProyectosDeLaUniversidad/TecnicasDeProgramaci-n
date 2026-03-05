
package console;

import java.util.ArrayList;
import java.util.Scanner;

public class Console {
private int [] num; 
    public Console(int [] nums) {
        num=nums;       
    }
    public int readInteger() {        
        int mayor = 0;
        for (int i = 0; i < this.num.length; i++) {
            if (this.num [i] > mayor) {
                mayor = this.num [i];                 
            }   
        }        
        return mayor;
    }   
}
