package votingsystem.model;

public class Candidate {
    private final int id;
    private final String name;
    private final String party;
    private final int voteCount;

    // Stores candidate details loaded from the database.
    public Candidate(int id, String name, String party, int voteCount) {
        this.id = id;
        this.name = name;
        this.party = party;
        this.voteCount = voteCount;
    }

    // Returns the candidate id.
    public int getId() {
        return id;
    }

    // Returns the candidate name.
    public String getName() {
        return name;
    }

    // Returns the candidate party name.
    public String getParty() {
        return party;
    }

    // Returns the total votes received by the candidate.
    public int getVoteCount() {
        return voteCount;
    }

    // Returns readable text for radio buttons and lists.
    @Override
    public String toString() {
        return name + " (" + party + ")";
    }
}
