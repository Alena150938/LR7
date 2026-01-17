package Java;

class SuperClass2 {
    private String textField;

    public SuperClass2(String text) {
        this.textField = text;
    }

    public void setTextField(String text) {
        this.textField = text;
    }

    public int getLength() {
        return textField.length();
    }

    public String getTextField() {
        return textField;
    }
}

class SubClass2 extends SuperClass2 {
    public int intField;

    public SubClass2(String text, int number) {
        super(text);
        this.intField = number;
    }

    public void setValues() {
        super.setTextField("default");
        this.intField = 0;
    }

    @Override
    public void setTextField(String text) {
        super.setTextField(text);
        this.intField = text.length();
    }

    public void setValues(int number) {
        super.setTextField("number: " + number);
        this.intField = number;
    }

    public void setValues(String text, int number) {
        super.setTextField(text);
        this.intField = number;
    }
}
public class Lesson_2 {
    public static void main(String[] args) {
        SubClass2 obj = new SubClass2("Начальный текст", 100);

        System.out.println("Изначально: текст = " + obj.getTextField() +
                ", число = " + obj.intField +
                ", длина = " + obj.getLength());

        obj.setValues();
        System.out.println("После setValues(): текст = " + obj.getTextField() +
                ", число = " + obj.intField);

        obj.setTextField("Новый текст");
        System.out.println("После setTextField(): текст = " + obj.getTextField() +
                ", число = " + obj.intField);

        obj.setValues(500);
        System.out.println("После setValues(int): текст = " + obj.getTextField() +
                ", число = " + obj.intField);

        obj.setValues("Финальный текст", 999);
        System.out.println("После setValues(String, int): текст = " + obj.getTextField() +
                ", число = " + obj.intField);
    }
}

