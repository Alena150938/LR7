package Java;

class SuperClass1 {
    private String textField;

    public SuperClass1(String text) {
        this.textField = text;
    }

    @Override
    public String toString() {
        return "SuperClass1{" +
                "textField='" + textField + '\'' +
                '}';
    }
}

class SubClass1 extends SuperClass1 {
    private String anotherTextField;

    public SubClass1(String text1) {
        super(text1);
        this.anotherTextField = "default";
    }

    public SubClass1(String text1, String text2) {
        super(text1);
        this.anotherTextField = text2;
    }

    @Override
    public String toString() {
        return "SubClass1{" +
                "super.toString()=" + super.toString() +
                ", anotherTextField='" + anotherTextField + '\'' +
                '}';
    }
}

public class Lesson_1 {

    public static void main(String[] args) {
        SuperClass1 obj1 = new SuperClass1("Текст суперкласса");
        SubClass1 obj2 = new SubClass1("Первый текст");
        SubClass1 obj3 = new SubClass1("Первый текст", "Второй текст");

        System.out.println(obj1);
        System.out.println(obj2);
        System.out.println(obj3);
    }
}
