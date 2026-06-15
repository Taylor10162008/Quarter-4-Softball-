public class Player {

    private String name;
    private double ba;
    private int hr;
    private int strikeouts;
    private int walks;

    public Player(String name, double ba,
                  int hr, int strikeouts, int walks) {

        this.name = name;
        this.ba = ba;
        this.hr = hr;
        this.strikeouts = strikeouts;
        this.walks = walks;
    }


	public String getName() {
        return name;
    }

    public double getBA() {
        return ba;
    }

    public int getHR() {
        return hr;
    }

    public int getStrikeouts() {
        return strikeouts;
    }

    public int getWalks() {
        return walks;
    }
}