// --- Strategy Interface for Walk ---
interface WalkableRobot{
    void walk();
}

// --- Concrete Strategies for walk ---
class NormalWalk implements WalkableRobot{
    @Override
    public void walk(){
        System.out.println("Walking normally...");
    }
}

class NoWalk implements WalkableRobot{
    @Override
    public void walk(){
        System.out.println("Cannot walk...");
    }
}

// --- Strategy Interface for Talk ---
interface TalkableRobot{
    void talk();
}

// --- Concrete Strategies for Talk ---
class NormalTalk implements TalkableRobot{
    @Override
    public void talk(){
        System.out.println("Talking normally...");
    }
}

class NoTalk implements TalkableRobot{
    @Override
    public void talk(){
        System.out.println("Cannot talk...");
    }
}

// --- Strategy Interface for Fly ---
interface FlyableRobot{
    void fly();
}

class NormalFly implements FlyableRobot{
    @Override
    public void fly(){
        System.out.println("Flying normally...");
    }
}

class NoFly implements FlyableRobot{
    @Override
    public void fly(){
        System.out.println("Cannot Fly...");
    }
}

interface ProjectRobot{
    void project();
}

class CompanionProjection implements ProjectRobot{
    @Override
    public void project(){
        System.out.println("Displaying friendly companion features...");
    }
}

class WorkerProjection implements ProjectRobot{
    @Override
    public void project(){
        System.out.println("Displaying worker efficiency stats...");
    }
}

class Robot {
    protected WalkableRobot walkableRobot;
    protected TalkableRobot talkableRobot;
    protected FlyableRobot flyableRobot;
    protected ProjectRobot projectRobot;

    public Robot(WalkableRobot w, TalkableRobot t, FlyableRobot f, ProjectRobot p){
        this.walkableRobot = w;
        this.talkableRobot = t;
        this.flyableRobot = f;
        this.projectRobot = p;
    }
    
    public void walk(){
        walkableRobot.walk();
    }

    public void talk(){
        talkableRobot.talk();
    }

    public void fly(){
        flyableRobot.fly();
    }

    public void project(){
        projectRobot.project();
    }
}

public class StrategyDesignPattern {
    public static void main(String[] args) {
        Robot robot1 = new Robot(new NormalWalk(), new NormalTalk(), new NoFly(), new CompanionProjection());
        robot1.walk();
        robot1.talk();
        robot1.fly();
        robot1.project();
        
        System.out.println("--------------------------");

        Robot robot2 = new Robot(new NoWalk(), new NoTalk(), new NormalFly(), new WorkerProjection());
        robot2.walk();
        robot2.talk();
        robot2.fly();
        robot2.project();
    }    
}