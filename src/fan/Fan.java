package fan;

public class Fan {
    private int id;
    private boolean isOn = false;
    private Speed speed;

    public enum Speed {
        OFF, LOW, MEDIUM, HIGH;

        public Speed increaseSpeed() {
            if (this == OFF) return LOW;
            if (this == LOW) return MEDIUM;
            return HIGH;
        }

        public Speed decreaseSpeed() {
            if (this == HIGH) return MEDIUM;
            if (this == MEDIUM) return LOW;
            return OFF;
        }
    }

    public Fan() {
        this.speed = Speed.OFF;
    }

    public boolean switchOn() {
        isOn = true;
        speed = Speed.LOW;
        System.out.println("Turning on the fan at low speed.");
        return false;
    }

    public void switchOff() {
        isOn = false;
        speed = Speed.OFF;
        System.out.println("Turning off the fan.");
    }

    public void increaseSpeed() {
        if (!isOn) {
            System.out.println("Please switch on the fan first.");
        } else {
            speed = speed.increaseSpeed();
            System.out.println("Increasing fan speed to: " + speed);
        }
    }

    public void decreaseSpeed() {
        if (!isOn) {
            System.out.println("Please switch on the fan first.");
        } else {
            speed = speed.decreaseSpeed();
            System.out.println("Decreasing fan speed to: " + speed);
        }
    }

    public Speed getSpeed() {
        return speed;
    }

    public boolean isOn() {
        return isOn;
    }


    public void setId(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    @Override
    public String toString() {
        return "Fan{" +
                "id=" + id +
                ", isOn=" + isOn +
                ", speed=" + speed +
                '}';
    }
}
