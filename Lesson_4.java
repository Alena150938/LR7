package Java;

class ClassA {
    public char charField;

    public ClassA(char symbol) {
        this.charField = symbol;
    }

    public ClassA(ClassA original) {
        this.charField = original.charField;
    }

    @Override
    public String toString() {
        return "ClassA{" +
                "charField=" + charField +
                '}';
    }
}

class ClassB extends ClassA {
    public String textField;

    public ClassB(char symbol, String text) {
        super(symbol);
        this.textField = text;
    }

    public ClassB(ClassB original) {
        super(original);
        this.textField = original.textField;
    }

    @Override
    public String toString() {
        return "ClassB{" +
                "charField=" + charField +
                ", textField='" + textField + '\'' +
                '}';
    }
}

class ClassC extends ClassB {
    public int intField;

    public ClassC(char symbol, String text, int number) {
        super(symbol, text);
        this.intField = number;
    }

    public ClassC(ClassC original) {
        super(original);
        this.intField = original.intField;
    }

    @Override
    public String toString() {
        return "ClassC{" +
                "charField=" + charField +
                ", textField='" + textField + '\'' +
                ", intField=" + intField +
                '}';
    }
}
public class Lesson_4 {
    public static void main(String[] args) {

        ClassA objA = new ClassA('A');
        ClassB objB = new ClassB('B', "Текст B");
        ClassC objC = new ClassC('C', "Текст C", 100);

        ClassA copyA = new ClassA(objA);
        ClassB copyB = new ClassB(objB);
        ClassC copyC = new ClassC(objC);

        System.out.println("Оригиналы:");
        System.out.println(objA);
        System.out.println(objB);
        System.out.println(objC);

        System.out.println("\nКопии:");
        System.out.println(copyA);
        System.out.println(copyB);
        System.out.println(copyC);

        objA.charField = 'X';
        objB.textField = "Измененный";
        objC.intField = 999;

        System.out.println("\nПосле изменения оригиналов:");
        System.out.println("Оригинал A: " + objA);
        System.out.println("Копия A: " + copyA);
        System.out.println("Оригинал B: " + objB);
        System.out.println("Копия B: " + copyB);
        System.out.println("Оригинал C: " + objC);
        System.out.println("Копия C: " + copyC);
    }
}
