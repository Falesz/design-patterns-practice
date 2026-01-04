public class Merchant {
    @FunctionalInterface
    public interface BusinessActivity {
        public void doBusiness(Merchant merchant);
    }

    private int gold;
    private int courtRenown;
    private int bodyguardCount;

    public Merchant() {
        this.gold = 2500;
        this.courtRenown = 5;
        this.bodyguardCount = 2;
    }

    public void doBusiness(BusinessActivity activity) {
        activity.doBusiness(this);
    }

    public void earnGold(int profit) { this.gold += profit; }
    public void gainRenown(int renown) { this.courtRenown += renown; }
    public void extendBodyguardRetinue(int headcount) { this.bodyguardCount += headcount; }

    public int getGold() { return this.gold; }
    public int getCourtRenown() { return this.courtRenown; }
    public int getBodyguardCount() { return this.bodyguardCount; }
}