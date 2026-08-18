package br.edu.insper.desagil.aps1;

public class Leibniz {
    public double aproxima(int n) {
        double pi = 4;
        double fracao = 1;
        int i = 1;

        while (i < n){
            i += 1;
            if (i % 2 == 0) {
                fracao -= (1.0 / (2 * i - 1));
            } else {
                fracao += (1.0 / (2 * i - 1));
            }
        }

        pi = pi * fracao;

        return pi;
    }
}
