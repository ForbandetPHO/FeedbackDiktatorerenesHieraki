public class MilitaryDictator extends Leader implements PowerActions {
    private String militaryRank;

    public MilitaryDictator(String name, String country, int yearsInPower, String militaryRank) {
        super(name, country, yearsInPower);
        this.militaryRank = militaryRank;
    }

    @Override
    public String giveSpeech() {
        return "Military dictator " + getName() + " Gives speech about Military strength and the power of vodka as breakfast.";
    }

    @Override
    public String printDetails() {
        return "Name: " + getName() +
                "\nCountry: " + getCountry() +
                "\nYears in Power: " + getYearsInPower() +
                "\nMilitary Rank: " + militaryRank;
    }

    @Override
    public String implementPolicy() {
        return "Military dictator " + getName() + " implements their policy like a badass!";
    }

    @Override
    public String repressOpposition() {
        return "Military dictator " + getName() + " represses their opposition with big fucking guns!!!";
    }

    @Override
    public String holdParade() {
        return "Military dictator " + getName() + " holds big parade with GUUNNSSS!!";
    }
}
