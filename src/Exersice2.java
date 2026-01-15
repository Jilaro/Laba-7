class SuperClass2 {
    private String text;

    public SuperClass2(String text) {
        this.text = text;
    }

    public void setValue(String text) {
        this.text = text;
    }

    public int length() {
        return text.length();
    }

    protected String getText() {
        return text;
    }
}

class SubClass2 extends SuperClass2 {
    public int number;

    public SubClass2(int number, String text) {
        super(text);
        this.number = number;
    }

    public void setValue() {
        super.setValue("");
        number = 0;
    }

    @Override
    public void setValue(String text) {
        super.setValue(text);
    }

    public void setValue(int number) {
        this.number = number;
    }

    public void setValue(String text, int number) {
        super.setValue(text);
        this.number = number;
    }

    @Override
    public String toString() {
        return "SubClass2: text=" + getText() + ", number=" + number;
    }
}

public class Exersice2 {
    public static void main(String[] args) {
        SuperClass2 a = new SuperClass2("Hello");
        System.out.println(a.length());

        SubClass2 b = new SubClass2(10, "Java");
        System.out.println(b);

        b.setValue();
        System.out.println(b);

        b.setValue("World");
        b.setValue(5);
        System.out.println(b);

        b.setValue("Test", 20);
        System.out.println(b);
    }
}
