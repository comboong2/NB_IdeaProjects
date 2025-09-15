public class Radio {
    private int volume;
    private int channel;
    private boolean power;
    private String frequency; // AM,FM
    private static final int maxVolume = 100;
    private static final int minVolume = 0;
    private static final int maxChannel = 100;
    private static final int minChannel = 1;

    public int getVolume() {
        return volume;
    }

    public void VolumeUp() {
        volume = volume + 5;
    }

    public void VolumeDown() {
        volume = volume - 5;
    }

    public int getChannel() {
        return channel;
    }

    public void setChannel(int channel) {
        this.channel = channel;
    }

    public void ChannelUp() {
        if (channel == maxChannel) {
            channel = minChannel;
        } else
            this.channel = channel + 1;
    }

    public void ChannelDown() {
        if (channel == minChannel) {
            channel = maxChannel;
        } else
            this.channel = channel - 1;
    }

    public void isPower() {
        if (power == true) {
            System.out.println("On");
        } else {
            System.out.println("Off");
        }
    }

    public void PowerOn() {
        power = true;
    }

    public void PowerOff() {
        power = false;
    }

    public String getFrequency() {
        return frequency;
    }

    public void FrequencyChange(String frequency) {
        if (frequency == "Am") {
            frequency = "FM";
        } else if (frequency == "FM") {
            frequency = "AM";
        }
    }

    public Radio() {
        volume = 50;
        power = false;
        frequency = "FM";
        channel = 1;
    }
}