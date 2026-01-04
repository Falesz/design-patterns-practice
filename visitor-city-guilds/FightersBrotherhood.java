public class FightersBrotherhood implements Guild {
    @Override
    public void conductPolitics() {
        System.out.println("Fighters' Brotherhood: We shall protect the city from bandits and monsters!");
    }

    @Override
    public void acceptVisitor(GuildVisitor visitor) {
        visitor.visitFightersBrotherhood(this);
    }
}