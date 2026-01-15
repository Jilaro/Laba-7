class SuperClass4 {
    public char symbol;

    public SuperClass4(char symbol) {
        this.symbol = symbol;
    }

    public SuperClass4(SuperClass4 other) {
        this.symbol = other.symbol;
    }

    @Override
    public String toString() {
        return "SuperClass4: symbol=" + symbol;
    }
}

class MiddleClass4 extends SuperClass4 {
    public String text;

    public MiddleClass4(char symbol, String text) {
        super(symbol);
        this.text = text;
    }

    public MiddleClass4(MiddleClass4 other) {
        super(other);
        this.text = other.text;
    }

    @Override
    public String toString() {
        return "MiddleClass4: symbol=" + symbol + ", text=" + text;
    }
}

class SubClass4 extends MiddleClass4 {
    public int number;

    public SubClass4(char symbol, String text, int number) {
        super(symbol, text);
        this.number = number;
    }

    public SubClass4(SubClass4 other) {
        super(other);
        this.number = other.number;
    }

    @Override
    public String toString() {
        return "SubClass4: symbol=" + symbol + ", text=" + text + ", number=" + number;
    }
}

public class Exersice4 {
    public static void main(String[] args) {
        SubClass4 a = new SubClass4('A', "Hello", 10);
        SubClass4 b = new SubClass4(a);

        System.out.println(a);
        System.out.println(b);
    }
}
