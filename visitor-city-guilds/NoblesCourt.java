public class NoblesCourt implements Guild {
    @Override
    public void conductPolitics() {
        System.out.println("Nobles' Court: We shall rule the land!");
    }

    @Override
    public void acceptVisitor(GuildVisitor visitor) {
        visitor.visitNoblesCourt(this);
    }
}