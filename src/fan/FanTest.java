package fan;

public class FanTest {

    public static void main(String[] args) {
        Fan f1 = new Fan();

        f1.setId(1);

        if(f1.switchOn()) {
            f1.switchOff();
        }

        if (!f1.switchOn()) {
            f1.switchOff();
        }
        speedtest ts;
        ts=speedtest.LOW;
        System.out.println(ts);
        ts=speedtest.HIGH;
        System.out.println(ts);



    }
}


