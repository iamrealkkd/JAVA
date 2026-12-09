class Perimeter{
    double a;
    double b;
    Perimeter(double a, double b){
        this.a = a;
        this.b = b;
    }
    double calculate(){
        return 2 * (a + b);
    }
    void show(){
        double x = calculate();
        System.out.println("Length " + a);
        System.out.println("Breadth " + b);
        System.out.println("Perimeter " + x);
    }
}
class Area extends Perimeter{
    double h;
    double area;
    Area(double a, double b, double h){
        super(a, b);
        this.h = h;
    }
    void doarea(){
        area = b * h;
    }

    void show(){
        doarea();
        super.show();
        System.out.println("Area " + area);
    }
}


public class _02_0_perimeter {
    public static void main(String[] args){
        Area a = new Area(50, 10, 25);
        a.show();
    }
}
