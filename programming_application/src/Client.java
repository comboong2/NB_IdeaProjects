public class Client {
    private String name;
    private int phoneNum;
    private int num;
    private int rrn; //주민등록번호

    public int getPhoneNum() {
        return phoneNum;
    }

    public int getRrn() {
        return rrn;
    }

    public String getName() {
        return name;
    }

    public void setPhoneNum(int phoneNum) {
        this.phoneNum = phoneNum;
    }

    public Client(String name, int phoneNum, int rrn) {
        this.name = name;
        this.phoneNum = phoneNum;
        this.rrn = rrn;
        num = nextNum();
    }

    private static int currentNum=0;
    private static int nextNum(){
        return ++currentNum;
    }
}