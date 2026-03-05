
package com.modelo;

import java.util.Objects;

public class Alumno implements Comparable<Alumno>{
    String name;
    int nota;

    public Alumno(String name, int nota) {
        this.name = name;
        this.nota = nota;
    }

    public Alumno() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getNota() {
        return nota;
    }

    public void setNota(int nota) {
        this.nota = nota;
    }

    @Override
    public String toString() {
        return name + ", nota=" + nota;
    }

    @Override
    public int hashCode() {
        return Objects.hash(name,nota);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Alumno other = (Alumno) obj;
        if (this.nota != other.nota) {
            return false;
        }
        return Objects.equals(this.name, other.name)&&
                Objects.equals(nota, other.nota);
    }

    @Override
    public int compareTo(Alumno o) {
//        if (this.name == null) {
//            return 0;
//        }
//        return this.name.compareTo(o.name);
        if (this.nota == o.nota) {
            return 0;
        }
        if (this.nota > o.nota) {
            return 1;
        }else{
            return -1;
        }

    }
    
    
}
