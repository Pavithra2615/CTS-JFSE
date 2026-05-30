import java.lang.reflect.Method;

public class ReflectionDemo {

    public static void main(String[] args) {

        try {

            Class<?> cls =
                    Class.forName("Student");

            System.out.println("Class Name: "
                    + cls.getName());

            Method[] methods =
                    cls.getDeclaredMethods();

            System.out.println("\nMethods:");

            for(Method m : methods) {

                System.out.println(
                        "Method Name: "
                        + m.getName());

                System.out.println(
                        "Parameter Count: "
                        + m.getParameterCount());
            }

            Object obj =
                    cls.getDeclaredConstructor()
                    .newInstance();

            Method method =
                    cls.getDeclaredMethod(
                    "showDetails");

            System.out.println(
                    "\nInvoking Method:");

            method.invoke(obj);

        } catch(Exception e) {

            System.out.println(e);
        }
    }
}