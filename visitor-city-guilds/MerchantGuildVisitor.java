public class MerchantGuildVisitor implements GuildVisitor {
    private final Merchant merchant;

    public MerchantGuildVisitor(Merchant merchant) {
        this.merchant = merchant;
    }

    @Override
    public void visitNoblesCourt(NoblesCourt nobles) {
        System.out.println("The merchant visits the Noble's court, where they are currently conducting politics:");
        nobles.conductPolitics();

        this.merchant.doBusiness(merchant -> {
            merchant.earnGold(merchant.getCourtRenown() * 20);
            merchant.gainRenown(3);
        });
        
        System.out.println("The merchant brings good trade to the Nobles Court, gaining profits and increasing their renown with the local aristocracy!");
        System.out.println(this.merchant);
    }

    @Override
    public void visitFightersBrotherhood(FightersBrotherhood fighters) {
        System.out.println("The merchant visits the Fighter's brotherhood, where they are currently feasting and fighting!");
        fighters.conductPolitics();

        this.merchant.doBusiness(merchant -> {
            merchant.earnGold(-50);
            merchant.extendBodyguardRetinue(2);
        });

        System.out.println("The merchant hires bodyguards from the Fighters' Brotherhood to protect his caravans on the road!");
        System.out.println(this.merchant);
    }

    @Override
    public void visitThievesEnclave(ThievesEnclave thieves) {
        System.out.println("The merchant visits the Thieves' Enclave, where they are currently dealing in shady matters!");
        thieves.conductPolitics();

        this.merchant.doBusiness(merchant -> {
            merchant.earnGold(-200);
        });

        System.out.println("The merchant pays dividends to the Thieves' Enclave so that they may travel safely on the roads!");
        System.out.println(this.merchant);
    }
}