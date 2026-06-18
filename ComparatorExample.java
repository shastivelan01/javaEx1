import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Comparator;

class ComparatorExample {
    public static void main(String[] args) {

        Comparator <Student> com = new Comparator<Student>() {

            public int compare(Student i , Student j ){
                if(i.age> j.age){
                    return 1;
                }
                else{
                    return -1;
                }
            }
            
        };
        


        List <Student> std = new ArrayList<Student>();

        std.add(new Student(45, "Rajan"));
        std.add(new Student(56, "Velu"));
        std.add(new Student(45, "Thambi"));
        std.add(new Student(50, "Anbu"));
        std.add(new Student(67, "Jawa palani"));

    

        Collections.sort(std,com);


        for(Student s : std)
          System.out.println(s.toString());


    }
}

class Student{

    int age;
    String name;

    Student(int age , String name){
        this.age = age;
        this.name = name; 
    }

    
    public String toString() {
        return "Student [age=" + age + ", name=" + name + "]";
    }
}