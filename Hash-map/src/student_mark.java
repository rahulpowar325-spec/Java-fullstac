import javax.xml.namespace.QName;
import java.util.HashMap;
public class student_mark {
    public static void main (String[] args){

        HashMap<String,Integer>student_mark=new HashMap<>();
        System.out.println(student_mark.getClass().getSimpleName()); // get data type

        student_mark.put("Rahul",70);
        student_mark.put("rajan",50);
        student_mark.put("atherv",90);

        // get value from Hashmap [.get()]
        System.out.println(student_mark.get("Rahul"));

        // ture or fulse [.containsValue()]
        System.out.println(student_mark.containsValue(70));

        // Replace or update value [.put() / .replace()]
        student_mark.put("Rahul",88);


        // remove or delete value [.remove() / .clear()]
        student_mark.remove("rajan");

        // find size of Hashmap [.size()]
        System.out.println(student_mark.size());

        // use for
        for(String name: student_mark.keySet()) {
            System.out.println(name);
            System.out.println(student_mark.get(name));
        }

        for (HashMap.Entry <String,Integer> entry : student_mark.entrySet()){
                System.out.println("name:"+ entry.getKey());
                System.out.println("value:"+ entry.getValue());

        }
        // Use foreach
        student_mark.forEach((name,mark)->{
            System.out.println(name +"="+mark);
        });


    }
}


