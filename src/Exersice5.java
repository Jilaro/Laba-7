class SuperClass5 {
    private String text;

    public SuperClass5(String text) {
        this.text = text;
    }

    protected String getText() {
        return text;
    }

    public void show() {
        System.out.println("SuperClass5: text=" + text);
    }
}

class SubClass5A extends SuperClass5 {
    protected int number;

    public SubClass5A(String text, int number) {
        super(text);
        this.number = number;
    }

    @Override
    public void show() {
        System.out.println("SubClass5A: text=" + getText() + ", number=" + number);
    }
}

class SubClass5B extends SuperClass5 {
    protected char symbol;

    public SubClass5B(String text, char symbol) {
        super(text);
        this.symbol = symbol;
    }

    @Override
    public void show() {
        System.out.println("SubClass5B: text=" + getText() + ", symbol=" + symbol);
    }
}

public class Exersice5 {
    public static void main(String[] args) {
        SuperClass5 a = new SuperClass5("Base");
        SubClass5A b = new SubClass5A("First", 10);
        SubClass5B c = new SubClass5B("Second", 'A');

        a.show();
        b.show();
        c.show();

        SuperClass5 ref;

        ref = b;
        ref.show();

        ref = c;
        ref.show();
    }
}
