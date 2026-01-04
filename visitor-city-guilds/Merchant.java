public class Merchant {
    private int gold;
    private int courtRenown;
    private int bodyguardCount;

    public Merchant() {
        this.gold = 2500;
        this.bodyguardCount = 2;
    }

    public int getGold() { return this.gold; }
    public int getCourtRenown() { return this.courtRenown; }
    public int getBodyguardCount() { return this.bodyguardCount; }
}