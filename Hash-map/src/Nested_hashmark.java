import java.util.HashMap;

public class Nested_hashmark {

    public static void main(String[] args) {

        HashMap<String, HashMap<String, Object>> students = new HashMap<>();

        HashMap<String, Object> student1 = new HashMap<>();

        student1.put("age", 21);
        student1.put("course", "Java");
        student1.put("marks", 85);

        students.put("Rahul", student1);

        System.out.println(students);
        System.out.println(students.get("Rahul").get("course"));
        System.out.println(students.get("Rahul").get("marks"));
    }
}
