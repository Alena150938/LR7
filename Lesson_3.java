package Java;

class FirstClass {
    public int intField;

    public FirstClass(int number) {
        this.intField = number;
    }

    public void setValue(int number) {
        this.intField = number;
    }

    @Override
    public String toString() {
        return "FirstClass{" +
                "intField=" + intField +
                '}';
    }
}

class SecondClass extends FirstClass {
    public char charField;

    public SecondClass(int number, char symbol) {
        super(number);
        this.charField = symbol;
    }

    public void setValue(int number, char symbol) {
        super.setValue(number);
        this.charField = symbol;
    }

    @Override
    public String toString() {
        return "SecondClass{" +
                "intField=" + intField +
                ", charField=" + charField +
                '}';
    }
}

class ThirdClass extends SecondClass {
    public String textField;

    public ThirdClass(int number, char symbol, String text) {
        super(number, symbol);
        this.textField = text;
    }

    public void setValue(int number, char symbol, String text) {
        super.setValue(number, symbol);
        this.textField = text;
    }

    @Override
    public String toString() {
        return "ThirdClass{" +
                "intField=" + intField +
                ", charField=" + charField +
                ", textField='" + textField + '\'' +
                '}';
    }
}

public class Lesson_3 {

    public static void main(String[] args) {
        FirstClass obj1 = new FirstClass(10);
        SecondClass obj2 = new SecondClass(20, 'A');
        ThirdClass obj3 = new ThirdClass(30, 'B', "Текст");

        System.out.println(obj1);
        System.out.println(obj2);
        System.out.println(obj3);

        obj1.setValue(100);
        obj2.setValue(200, 'Z');
        obj3.setValue(300, 'X', "Новый текст");

        System.out.println("\nПосле изменений:");
        System.out.println(obj1);
        System.out.println(obj2);
        System.out.println(obj3);
    }
}
