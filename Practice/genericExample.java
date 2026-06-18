package Practice;

import java.util.ArrayList;

public class genericExample {
    public static void main(String[] args) {

        Infosis user = new Infosis();
        user.setAge(23);
        user.setName("Raju");

        ArrayList<Infosis> al = new ArrayList<>();
        al.add(user);

        Infosis o = al.get(0);
        System.out.println(o.getName());
        System.out.println(o.getAge());
    }
}

class Infosis {
    String name;
    int age;

    // // Infosis(String name, int age) {
    // //     this.name = name;
    // //     this.age = age;
    // }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
}
