package Additional;
import java.lang.reflect.Field;
public class ReflectionAttributesExample 
{
    public static void main(String[] args) {
        try {
            Employee emp = new Employee();
            Class<?> empClass = emp.getClass();
            System.out.println("Class Name: " + empClass.getName());
            Field[] fields = empClass.getDeclaredFields();
            System.out.println("\nDeclared Fields:");

            for (Field field : fields) {
                field.setAccessible(true);
                System.out.println("Field: " + field.getName() + " | Type: " + field.getType().getSimpleName());
                System.out.println("Original Value: " + field.get(emp));

                switch (field.getType().getSimpleName()) {
                    case "String":
                        field.set(emp, "John Smith");
                        break;
                    case "double":
                        field.set(emp, 75000.0);
                        break;
                    case "int":
                        field.set(emp, 202);
                        break;
                }

                System.out.println("Updated Value: " + field.get(emp));
                System.out.println();
            }
        } 
        catch (Exception e) 
        {
            e.printStackTrace();
        }
    }
}