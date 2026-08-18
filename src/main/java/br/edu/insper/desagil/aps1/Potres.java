package br.edu.insper.desagil.aps1;

public class Potres {
    public int calcula(int n) {
        int base = 3;
        int resul = 1;
        int i = 1;
        if (n == 1) {
            return 0;
        } else {
            while (resul<=n) {
                resul *= base;
                if (n == resul) {
                    return i;
                }
                i++;

            }
        }
        return -1;
    }
}
