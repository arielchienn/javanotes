public enum Day_68 {

    //在這邊設定的會call constructor
    SUNDAY(1), MONDAY(2), TUESDAY(3);

    private final int dayNumber;

    //一定要有這個constructor
    Day_68(int dayNumber) {
        this.dayNumber = dayNumber;
    }

    public int getDayNumber(){
        return this.dayNumber;
    }
}
