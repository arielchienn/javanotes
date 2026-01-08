//可以implements多個interface
public class Fish_49 implements Predator_49, Prey_49 {

    @Override
    //為何這裡要+public(問題)
    public void flee(){
        System.out.println("run!");
    }

    public void hunt(){
        System.out.println("attack!");
    };
}
