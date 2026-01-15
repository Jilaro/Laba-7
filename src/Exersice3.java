class SuperClass3 {
    public int number;

    public SuperClass3(int number) {
        this.number = number;
    }

    public void setValue(int number) {
        this.number = number;
    }

    @Override
    public String toString() {
        return "SuperClass3: number=" + number;
    }
}

class MiddleClass3 extends SuperClass3 {
    public char symbol;

    public MiddleClass3(int number, char symbol) {
        super(number);
        this.symbol = symbol;
    }

    public void setValue(int number, char symbol) {
        this.number = number;
        this.symbol = symbol;
    }

    @Override
    public String toString() {
        return "MiddleClass3: number=" + number + ", symbol=" + symbol;
    }
}

class SubClass3 extends MiddleClass3 {
    public String text;

    public SubClass3(int number, char symbol, String text) {
        super(number, symbol);
        this.text = text;
    }

    public void setValue(int number, char symbol, String text) {
        this.number = number;
        this.symbol = symbol;
        this.text = text;
    }

    @Override
    public String toString() {
        return "SubClass3: number=" + number + ", symbol=" + symbol + ", text=" + text;
    }
}

public class Exersice3 {
    public static void main(String[] args) {
        SuperClass3 a = new SuperClass3(5);
        MiddleClass3 b = new MiddleClass3(10, 'A');
        SubClass3 c = new SubClass3(20, 'B', "Hello");

        System.out.println(a);
        System.out.println(b);
        System.out.println(c);

        c.setValue(30, 'C', "World");
        System.out.println(c);
    }
}
