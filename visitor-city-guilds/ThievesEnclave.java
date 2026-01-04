public class ThievesEnclave implements Guild {
    @Override
    public void conductPolitics() {
        System.out.println("Thieves' Enclave: We shall keep the gold flowing, whatever it takes!");
    }

    @Override
    public void acceptVisitor(GuildVisitor visitor) {
        visitor.visitThievesEnclave(this);
    }
}