
package com.mycompany.example;

import java.util.function.Function;

public class example {
    public static Function<String, Integer> functionLambdaSintaxis(){
        return x -> x.length();
    }

    public static void main(String[] args) {
        Function functionLambdaSintaxis = example.functionLambdaSintaxis();
    }
}
