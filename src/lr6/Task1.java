package lr6;

public class Task1 {

    static class MyClass {
        char symbol;
        String text;

        public void setValue(char symbol) {
            this.symbol = symbol;
        }

        public void setValue(String text) {
            this.text = text;
        }

        public void setValue(char[] symbols) {
            if (symbols.length == 1) {
                this.symbol = symbols[0];
            } else {
                this.text = new String(symbols);
            }
        }

        public void showValues() {
            System.out.println("Символ: " + symbol);
            System.out.println("Текст: " + text);
            System.out.println();
        }
    }

    public static void main(String[] args) {

        MyClass obj = new MyClass();

        obj.setValue('A');
        obj.showValues();

        obj.setValue("Hello");
        obj.showValues();

        char[] array1 = {'B'};
        obj.setValue(array1);
        obj.showValues();

        char[] array2 = {'J', 'a', 'v', 'a'};
        obj.setValue(array2);
        obj.showValues();
    }
}