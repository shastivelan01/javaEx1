package Practice;

public class objectExample {

    public static void main(String[] args) {
        objectExample outer = new objectExample();
        employee e = outer.new employee(18,"ichigo");
        System.out.println(e.age+e.name);

    }

    class employee{

        int age ;
        String name;

        public employee(int age , String name){
            this.age = age;
            this.name = name;
        }
    }
    
}
