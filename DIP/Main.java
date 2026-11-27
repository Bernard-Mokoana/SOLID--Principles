interface  IVersionControl {
    void commit(String message);
    void push();
    void pull();
}

class  GitVersionControl implements  IVersionControl {
    public void commit(String message) {
        System.out.println("Commiting changes: " + message);
    }

    public void push() {
        System.out.println("Pushing changes to repository.");
    }

    public void pull() {
        System.out.println("Pulling changes from repositories.");
    }
}

class DevelopmentTeam {
    private final IVersionControl versionControl;

    DevelopmentTeam(IVersionControl versionControl) {
        this.versionControl = versionControl;
    }

    void makeCommit(String message) {
        versionControl.commit(message);
    }
    void performPush() {
        versionControl.push();
    }
    void  performPull() {
        versionControl.pull();
    }
}

public class Main {
   public static void main(String[] args) {
    GitVersionControl git = new GitVersionControl();
    DevelopmentTeam team = new DevelopmentTeam(git);

    team.makeCommit("Initial Commit");
    team.performPush();
    team.performPull();
   } 
}