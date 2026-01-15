class SuperClass {
    private String text;

    public SuperClass(String text) {
        this.text = text;
    }

    @Override
    public String toString() {
        return "SuperClass: " + text;
    }
}

class SubClass extends SuperClass {
    private String extraText;

    public SubClass(String text) {
        super(text);
        this.extraText = "";
    }

    public SubClass(String text, String extraText) {
        super(text);
        this.extraText = extraText;
    }

    @Override
    public String toString() {
        return "SubClass: " + super.toString() + ", " + extraText;
    }
}

public class Exersice1 {
    public static void main(String[] args) {
        SuperClass a = new SuperClass("Hello");
        SubClass b = new SubClass("Hello");
        SubClass c = new SubClass("Hello", "World");

        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
    }
}
