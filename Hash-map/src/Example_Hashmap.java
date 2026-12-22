import java.util.HashMap;

public class Example_Hashmap
{
    public static void main(String[] args)
    {

        String name[]= {"rahul","rajan","abhay"};
        int value[]= {62,98,65};

        HashMap <String,Integer> Student =new HashMap<>();

        for(int i=0; i< name.length; i++)
        {
            Student.put(name[i],value[i]);
        }
        System.out.println(Student);
    }
}

