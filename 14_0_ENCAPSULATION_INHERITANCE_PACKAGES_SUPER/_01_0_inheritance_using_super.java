
import java.util.*;

class Library {
    String name;
    String Author;
    double p;

    Library(String n, String a, double price) {
        name = n;
        Author = a;
        p = price;
    }

    void show() {
        System.out.println("Book Name: " + name);
        System.out.println("Author: " + Author);
        System.out.println("Price: " + p);
    }
}

class Compute extends Library {
    int d;
    double f = 0;

    Compute(String n, String a, double price, int days) {
        super(n, a, price);
        d = days;
    }

    void fine() {
        int e = d - 7;

        if (e >= 1 && e <= 5) {
            f = e * 2;
        }
        else if (e >= 6 && e <= 10) {
            f = e * 3;
        }
        else if (e > 10) {
            f = e * 5;
        }
        else {
            f = 0;
        }
    }

    void show() {
        super.show();

        System.out.println("Days: " + d);
        System.out.println("Fine: " + f);

        double total = (p * 2 / 100 * d) + f;

        System.out.println("Total Amount: " + total);
    }
}

public class _01_0_inheritance_using_super {
    public static void main(String[] args) {

        Compute ob = new Compute("Java", "Junaid Sir", 500, 15);

        ob.fine();
        ob.show();
    }
}
