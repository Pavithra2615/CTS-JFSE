public class BytecodeDemo {

    public void greet() {

        System.out.println("Hello Java");

    }

    public static void main(String[] args) {

        BytecodeDemo obj =
                new BytecodeDemo();

        obj.greet();
    }
}