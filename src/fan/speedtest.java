package fan;

public enum speedtest {
    off,LOW,MEDIUM,HIGH;


    public speedtest increaseSpeed(){
        return switch (this){
            case off -> LOW;
            case LOW -> MEDIUM;
            case MEDIUM -> HIGH;
            default -> null;
        };
    }
    public speedtest decrease(){
        return switch(this){
            case HIGH -> MEDIUM;
            case MEDIUM -> LOW;
            case LOW -> LOW;
            default -> null;
        };
    }
}

