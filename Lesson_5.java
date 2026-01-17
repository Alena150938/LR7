package Java;

class SuperClass5 {
    private String textField;

    public SuperClass5(String text) {
        this.textField = text;
    }

    public void display() {
        System.out.println("SuperClass5: textField = " + textField);
    }

    public String getTextField() {
        return textField;
    }
}

class SubClassA extends SuperClass5 {
    protected int intField;

    public SubClassA(String text, int number) {
        super(text);
        this.intField = number;
    }

    @Override
    public void display() {
        System.out.println("SubClassA: textField = " + getTextField() +
                ", intField = " + intField);
    }
}

class SubClassB extends SuperClass5 {
    protected char charField;

    public SubClassB(String text, char symbol) {
        super(text);
        this.charField = symbol;
    }

    @Override
    public void display() {
        System.out.println("SubClassB: textField = " + getTextField() +
                ", charField = " + charField);
    }
}

public class Lesson_5 {

        public static void main(String[] args) {

            SuperClass5 superObj = new SuperClass5("Суперкласс текст");
            SubClassA subObjA = new SubClassA("Текст A", 123);
            SubClassB subObjB = new SubClassB("Текст B", 'X');

            System.out.println("Прямой вызов метода display():");
            superObj.display();
            subObjA.display();
            subObjB.display();

            System.out.println("\nВызов через переменную суперкласса:");
            SuperClass5 ref1 = superObj;
            SuperClass5 ref2 = subObjA;
            SuperClass5 ref3 = subObjB;

            ref1.display();
            ref2.display();
            ref3.display();

            System.out.println("\nДемонстрация полиморфизма в массиве:");
            SuperClass5[] objects = {superObj, subObjA, subObjB};

            for (SuperClass5 obj : objects) {
                obj.display();
            }
        }
}
