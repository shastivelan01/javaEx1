public class SealedExample{
    public static void main(String[] args) {
        
    }
}



sealed class Animal permits cat , dog {
    public void nail(){
        System.out.println("animal have nails");
    }

}

final class cat extends Animal {
    public void Fur(){
        System.out.println("cat have fur");
    }
}

non-sealed class dog extends Animal{
    void bark(){
        System.out.println("dog can bark");
    }

}

class Lion extends dog{

    void unknnown(){
        System.out.println("Lion fused with dog");
    }

}