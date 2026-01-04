public class Main {
    public static void main(String[] args) {
        Merchant merchant = new Merchant();
        GuildVisitor MGVisitor = new MerchantGuildVisitor(merchant);

        Guild nobles = new NoblesCourt();
        Guild fighters = new FightersBrotherhood();
        Guild thieves = new ThievesEnclave();

        nobles.acceptVisitor(MGVisitor);
        System.out.println("--------------------------------------------------------------------");
        fighters.acceptVisitor(MGVisitor);
        System.out.println("--------------------------------------------------------------------");
        thieves.acceptVisitor(MGVisitor);
        System.out.println("--------------------------------------------------------------------");
    }
}