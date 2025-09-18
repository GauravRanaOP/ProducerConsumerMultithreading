package TwentyFive.MultiThreading_Practise.ProduceConsumeProblem;

public class Company {

    boolean f = false;
    int n;
    synchronized public void produce_item(int n){
        if(f){
            try {
                wait();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        this.n = n;
        System.out.println("Produced item " + n);
        f = true;
        notify();
    }

    synchronized public int consume_item(){
        if(!f){
            try {
                wait();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        System.out.println("Consumed item " + this.n);
        f =false;
        notify();
        return this.n;
    }
}
