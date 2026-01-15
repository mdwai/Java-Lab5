interface Motor
{
    int capacity = 5;   // interface data member (public static final)
    void run();
    void consume();
}
class WashingMachine implements Motor
{
    public void run()
    {
        System.out.println("Motor is running");
    }
    public void consume()
    {
        System.out.println("Motor is consuming power");
    }
}
public class MotorDemo
{
    public static void main(String[] args)
    {
        WashingMachine wm = new WashingMachine();
        wm.run();
        wm.consume();
        // Checking interface data member
        System.out.println("Capacity of the motor is " + Motor.capacity);
    }
}
