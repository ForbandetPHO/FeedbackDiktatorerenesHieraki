public class PoliticalDictator extends Leader implements PowerActions {
    private String partyName;


    public PoliticalDictator(String name, String country, int yearsInPower, String partyName) {
        super(name, country, yearsInPower);
        this.partyName = partyName;
    }

    @Override
    public String giveSpeech() {
        return "Political dictator " + getName() + " Gives speech promoting the parties agenda and being super dramatic.";
    }

    @Override
    public String printDetails() {
        return "Name: " + getName() +
                "\nCountry: " + getCountry() +
                "\nYears in Power: " + getYearsInPower() +
                "\nParty Name: " + partyName;
    }

    @Override
    public String implementPolicy() {
        return "Political dictator " + getName() + " implements their policy with political intrigue";
    }

    @Override
    public String repressOpposition() {
        return "Political dictator " + getName() + " represses their opposition with fake news and slander";
    }

    @Override
    public String holdParade() {
        return "Political dictator " + getName() + " holds big political parade, using laser pistols !!";
    }
}
