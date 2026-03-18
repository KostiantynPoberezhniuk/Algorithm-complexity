package org.example.recursive;

public class Recursive {

    public static int recursFib(int n) {
        if (n == 0) return 0;
        if (n == 1) return 1;

        return recursFib(n - 1) + recursFib(n - 2);
    }
}
