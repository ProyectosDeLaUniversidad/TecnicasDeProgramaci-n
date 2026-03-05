//Huber Steven Arroyave Rojas
package escuela;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;


public class Escuela {
    public static abstract class Estudiante {
        private String nombre;
        private char gradoLetra;

        public String getNombre() {
            return nombre;
        }

        public void setNombre(String nombre) {
            this.nombre = nombre;
        }

        public char getGradoLetra() {
            return gradoLetra;
        }

        public abstract void setGradoLetra();
    }    

    public static class Undergrade extends Estudiante{
        private double gpa;

        public Undergrade(String nombre, double a, double b, double c) {
            super.nombre = nombre;
            this.gpa = (a+b+c)/3;
            this.setGradoLetra();
        }

        @Override
        public void setGradoLetra() {
            if (gpa>90 && gpa<=100) {
                super.gradoLetra = 'a';
            }
            else if (gpa>=80 && gpa<=90) {
                super.gradoLetra = 'b';
            }
            else if (gpa>=70 && gpa<=80) {
                super.gradoLetra = 'c';
            }
            else if (gpa>=60 && gpa<=70) {
                super.gradoLetra = 'd';
            }
            else{
                super.gradoLetra = 'f';
            }
        }

    }
        
    public static class Graduado extends Estudiante{
        private boolean pass1, pass2, pass3;

        public Graduado(String nombre, char a, char b, char c) {
            super.nombre = nombre;
            pass1 = a=='P';
            pass2 = b=='P';
            pass3 = c=='P';
            this.setGradoLetra();
        }
        
        @Override
        public void setGradoLetra() {
            if (pass1 && pass2 && pass3) {
                super.gradoLetra = 'P';
            }
            else{
                super.gradoLetra = 'N';
            }
        }

    }

    public static void main(String[] args) throws FileNotFoundException, IOException {
       
        Estudiante est[] = new Estudiante[10];
        
        try (FileReader fr = new FileReader("C:\\Users\\famil\\Downloads\\input.txt")) 
        {
            BufferedReader br = new BufferedReader(fr);

            String linea;
            int i = 0;
            while((linea=br.readLine())!=null){
                String[] newStr = linea.split("\\s+");
                if (Character.isDigit(newStr[1].charAt(0))) {
                    est[i] = new Undergrade(newStr[0],Double.parseDouble(newStr[1]),Double.parseDouble(newStr[2]),Double.parseDouble(newStr[3]));
                }else{
                    est[i] = new Graduado(newStr[0],newStr[1].charAt(0),newStr[2].charAt(0),newStr[3].charAt(0));
                }
                i++;
            }
            
        }
        catch (IOException e) {
            System.out.println("Error E/S: "+e);        
        }
        FileWriter fichero = null;
        PrintWriter pw = null;
        try
        {
            fichero = new FileWriter("C:\\Users\\famil\\Downloads\\output.txt");
            pw = new PrintWriter(fichero);
            
            for(Estudiante e : est){
                pw.println(e.nombre + " " + e.gradoLetra);
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
           try {
           if (null != fichero)
              fichero.close();
           } catch (Exception e2) {
              e2.printStackTrace();
           }
        }
    }
}
    

