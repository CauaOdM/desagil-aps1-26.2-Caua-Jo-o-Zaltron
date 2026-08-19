package br.edu.insper.desagil.aps1;

public class Eme {
    public String constroi(int n) {
        String resul = "";

        int linha = 2*n + 1;
        int coluna = 2*n + 4;

        for (int i = 0; i < linha; i++) {
            for (int k = 0; k< coluna; k++) {
                if  (k==0 ||  k == coluna - 1) {
                    resul+="M";
                } else if (i <=n && (k == i+1 ||k == coluna -1 - (i+1))) {
                    resul+="M";
                    
                } else {
                    resul+= " ";
                }
            }
            resul+= "\n";
        }

        return resul;
    }
}
