package Week3;

import java.util.ArrayList;
import java.util.Arrays;

// Q3: Immutable class (final class, final fields, no setters)
final class Name {
    private final String firstName;
    private final String lastName;

    public Name(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public String getFirstName() {
        return this.firstName;
    }

    public String getLastName() {
        return this.lastName;
    }

    @Override
    public String toString() {
        return this.firstName + " " + this.lastName;
    }
}

// Q1: Encapsulated superclass
class Competitor {
    private final int competitorID; // Q6
    private Name name;
    private String level;
    private String country;
    private final int[] scores;

    public Competitor(int competitorID, Name name, String level, String country, int[] scores) {
        // Q2: the ID is final, so it is validated here instead of in a setter
        if (competitorID < 0) {
            throw new IllegalArgumentException("CompetitorID cannot be negative");
        }
        if (scores.length != 5) {
            throw new IllegalArgumentException("Exactly 5 scores are required");
        }
        this.competitorID = competitorID;
        this.name = name;
        setLevel(level);
        this.country = country;
        this.scores = scores.clone();
    }

    // Q6
    // public void setCompetitorID(int competitorID) {
    //     this.competitorID = competitorID;
    // }

    public int getCompetitorID() {
        return this.competitorID;
    }

    public Name getName() {
        return this.name;
    }

    public String getLevel() {
        return this.level;
    }

    public String getCountry() {
        return this.country;
    }

    public int[] getScores() {
        return this.scores.clone();
    }

    public void setName(Name name) {
        this.name = name;
    }

    // Q2: only three levels are allowed
    public void setLevel(String level) {
        if (!"Beginner".equals(level) && !"Intermediate".equals(level) && !"Advanced".equals(level)) {
            throw new IllegalArgumentException("Level must be Beginner, Intermediate or Advanced");
        }
        this.level = level;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    // Q1: plain average (overridden in subclasses)
    public double getOverallScore() {
        return average();
    }

    // Q5: overload, false = average, true = weighted average based on level
    public double getOverallScore(boolean weighted) {
        if (!weighted) {
            return average();
        }
        int[] weights;
        if (this.level.equals("Beginner")) {
            weights = new int[] {1, 1, 1, 1, 1};
        } else if (this.level.equals("Intermediate")) {
            weights = new int[] {1, 1, 2, 2, 2};
        } else {
            weights = new int[] {1, 2, 2, 3, 3};
        }
        double total = 0;
        int weightSum = 0;
        for (int i = 0; i < this.scores.length; i++) {
            total += this.scores[i] * weights[i];
            weightSum += weights[i];
        }
        return total / weightSum;
    }

    protected double average() {
        return Arrays.stream(this.scores).average().orElse(0);
    }

    protected int[] sortedScores() {
        int[] copy = getScores();
        Arrays.sort(copy);
        return copy;
    }

    public String getFullDetails() {
        return "CompetitorID: " + this.competitorID + ", Name: " + this.name
                + ", Level: " + this.level + ", Country: " + this.country
                + ", Overall Score: " + String.format("%.2f", getOverallScore());
    }
}

// Q4: each subclass calculates the score differently
class BeginnerCompetitor extends Competitor {
    public BeginnerCompetitor(int id, Name name, String country, int[] scores) {
        super(id, name, "Beginner", country, scores);
    }

    @Override
    public double getOverallScore() {
        return Math.min(average() + 5, 100); // 5 bonus marks
    }
}

class IntermediateCompetitor extends Competitor {
    public IntermediateCompetitor(int id, Name name, String country, int[] scores) {
        super(id, name, "Intermediate", country, scores);
    }

    @Override
    public double getOverallScore() {
        int[] s = sortedScores();
        return (s[1] + s[2] + s[3] + s[4]) / 4.0; // drops the lowest
    }
}

class AdvancedCompetitor extends Competitor {
    public AdvancedCompetitor(int id, Name name, String country, int[] scores) {
        super(id, name, "Advanced", country, scores);
    }

    @Override
    public double getOverallScore() {
        int[] s = sortedScores();
        return (s[1] + s[2] + s[3]) / 3.0; // drops lowest and highest
    }

    public void extraTraining() {
        System.out.println("Advanced training is being performed..");
    }
}

class ArcheryCompetitor extends Competitor {
    public ArcheryCompetitor(int id, Name name, String level, String country, int[] scores) {
        super(id, name, level, country, scores);
    }

    @Override
    public double getOverallScore() {
        return sortedScores()[4]; // best round
    }

    public void getArrows() {
        System.out.println("Getting the number of arrows..");
    }
}

class EsportsCompetitor extends Competitor {
    public EsportsCompetitor(int id, Name name, String level, String country, int[] scores) {
        super(id, name, level, country, scores);
    }

    @Override
    public double getOverallScore() {
        int[] s = sortedScores();
        return (s[2] + s[3] + s[4]) / 3.0; // best three
    }

    public void getGamePlayed() {
        System.out.println("Getting games played..");
    }
}

class ShootingCompetitor extends Competitor {
    public ShootingCompetitor(int id, Name name, String level, String country, int[] scores) {
        super(id, name, level, country, scores);
    }

    @Override
    public double getOverallScore() {
        return sortedScores()[2]; // median
    }

    public void getGunType() {
        System.out.println("Getting gun type..");
    }
}

// Q7: final method
class CompetitionRules {
    public final void displayRules() {
        System.out.println("Rules: 5 rounds, each scored from 0 to 100.");
    }
}

class LocalCompetitionRules extends CompetitionRules {
    // Uncommenting this fails to compile, because a final method cannot be overridden.
    // @Override
    // public void displayRules() {
    //     System.out.println("New rules");
    // }
}

public class Main {
    public static void main(String[] args) {
        int[] scores = {70, 80, 65, 90, 85};

        System.out.println("Q1 & Q2: Encapsulation and validation");
        Competitor comp = new Competitor(101, new Name("Darshan", "Raval"), "Intermediate", "Nepal", scores);
        comp.setName(new Name("Aashutosh", "Chaudhary"));
        comp.setLevel("Beginner");
        comp.setCountry("Nepal");
        System.out.println(comp.getFullDetails());

        try {
            comp.setLevel("Extra-Beginner");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        try {
            new Competitor(-100, comp.getName(), "Beginner", "Nepal", scores);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("Q3: Immutable Name");
        Name name = new Name("Aashutosh", "Chaudhary");
        // name.firstName = "Anuja"; // compilation error: private and final
        System.out.println(name.getFirstName() + " " + name.getLastName());

        System.out.println("Q4 & Q5: Overriding and overloading");
        System.out.println(new BeginnerCompetitor(102, name, "Nepal", scores).getOverallScore());
        System.out.println(new IntermediateCompetitor(103, name, "Nepal", scores).getOverallScore());
        comp.setLevel("Advanced");
        System.out.println("Average: " + comp.getOverallScore(false));
        System.out.println("Weighted average: " + comp.getOverallScore(true));

        System.out.println("Q7: Final method");
        new LocalCompetitionRules().displayRules();

        System.out.println("Q8: Upcasting");
        Competitor c = new AdvancedCompetitor(104, new Name("Anuja", "Chy"), "Sweden", scores);
        System.out.println(c.getOverallScore()); // calls the AdvancedCompetitor version
        // c.extraTraining(); // compilation error
        // The compiler checks the reference type (Competitor), so only its methods are visible.
        // At runtime, the object type decides which overridden version runs.

        System.out.println("Q9: Upcast ArcheryCompetitor");
        Competitor archer = new ArcheryCompetitor(105, new Name("Darshan", "Raval"), "Advanced", "Spain", scores);
        System.out.println(archer.getOverallScore());
        // archer.getArrows(); // compilation error: cannot find symbol

        System.out.println("Q10: ArrayList of competitors");
        Competitor esports = new EsportsCompetitor(106, new Name("Anuja", "Chy"), "Intermediate", "Argentina", scores);
        Competitor shooter = new ShootingCompetitor(107, new Name("Darshan", "Raval"), "Beginner", "Bosnia", scores);

        ArrayList<Competitor> list = new ArrayList<>();
        list.add(archer);
        list.add(esports);
        list.add(shooter);
        for (Competitor each : list) {
            System.out.println(each.getFullDetails());
        }

        System.out.println("Q11: Downcasting");
        ((AdvancedCompetitor) c).extraTraining();

        System.out.println("Q12: Safe downcasting with instanceof");
        list.add(c);
        for (Competitor each : list) {
            if (each instanceof AdvancedCompetitor) {
                ((AdvancedCompetitor) each).extraTraining();
            } else if (each instanceof ArcheryCompetitor) {
                ((ArcheryCompetitor) each).getArrows();
            } else if (each instanceof EsportsCompetitor) {
                ((EsportsCompetitor) each).getGamePlayed();
            } else if (each instanceof ShootingCompetitor) {
                ((ShootingCompetitor) each).getGunType();
            }
        }

        System.out.println("Q13: Upcast then downcast");
        if (esports instanceof EsportsCompetitor) {
            EsportsCompetitor player = (EsportsCompetitor) esports;
            player.getGamePlayed();
        }

        System.out.println("Q14: ClassCastException");
        try {
            EsportsCompetitor wrong = (EsportsCompetitor) archer;
            wrong.getGamePlayed();
        } catch (ClassCastException e) {
            System.out.println("Cannot cast an ArcheryCompetitor to an EsportsCompetitor.");
        }
    }
}