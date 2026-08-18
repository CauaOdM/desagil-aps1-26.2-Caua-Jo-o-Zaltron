package br.edu.insper.desagil.aps1;

public class Senha {
    public boolean valida(String s) {
        boolean maiusculo = false;
        boolean minusculo = false;
        boolean nao_letra = false;

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            if (Character.isUpperCase(c)) {
                maiusculo = true;
           }

            if (!Character.isUpperCase(c)){
                if(Character.isLowerCase(c)) {
                    minusculo = true;
                } else {
                    nao_letra = true;
                }
            }
            }

        if (maiusculo && minusculo && nao_letra){
            return true;
        }
        return false;
    }
}
