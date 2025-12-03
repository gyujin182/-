package org.example;

public class Calc {

    public static int run(String exp) {

//        String[] bits = exp.split("\\+").trim(); x
        exp = exp.replace(" - ", " + -");
        if (exp.contains("+")){
        String[] bits = exp.split(" \\+ ");

        int sum = 0;
        for(int i = 0; i < bits.length; i++){
            sum += Integer.parseInt(bits[i]);
        }

        return sum;
        }
        else if (exp.contains("*")){
            String[] bits = exp.split(" \\* ");
            int mul = 1;
            for(int i = 0; i < bits.length; i++){
            mul *= Integer.parseInt(bits[i]);
        }
            return mul;
        }


        throw new RuntimeException("내도 잘 모른다.");   }

    }


