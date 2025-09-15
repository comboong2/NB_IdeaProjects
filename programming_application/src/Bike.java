public class Bike {
    private String color;    // 색상
    private boolean ride;
    private int speed;        // 속도
    private int gear;
    private final int MaxGear = 10;
    private final int MinGear = 1;
    private final int MaxSpeed = 50;
    private final int MinSpeed = 0;

    public String getColor() {
        return color;
    }

    public boolean isRide() {
        return ride;
    }

    public int getGear() {
        return gear;
    }

    public void setGear(int gear) {
        this.gear = gear;
    }

    public void rideOn() {
        ride = true;
    }

    public void rideOff() {
        ride = false;
    }

    public void speedUp() {
        if (speed + 10 >= MaxSpeed) {
            speed = MaxSpeed;
            System.out.println("최대속도 입니다");
        } else speed = speed + 10;
    }

    public void speedDown() {
        if (speed - 10 <= MinSpeed) {
            speed = MinSpeed;
            System.out.println("정지합니다.");
        } else speed = speed - 10;
    }

    public void GearUp() {
        if (MinGear <= gear && gear < MaxGear)
            gear++;
        else
            System.out.println("최대 기어입니다.");
    }

    public void GearDown() {
        if (gear <= MinGear)
            System.out.println("최소 기어입니다.");
        else
            gear--;
    }

    public int getSpeed() {
        return speed;
    }

    public Bike(String color) {
        rideOff();
        this.color = color;
        gear = 1;
        speed = 0;
    }
}