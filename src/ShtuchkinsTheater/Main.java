import ShtuchkinsTheater.AudienceMember;
import ShtuchkinsTheater.Director;
import ShtuchkinsTheater.Theater;

public class Main {
    public static <Theater> void main(String[] args) {

        Director director = new Director("Shtuchkin");
        Object Director = new Object();
        Theater theater = new Theater(Director);
        for (int i = 1; i <= 3; i++) {
            theater.addActor(new Actor("Actor_" + i));
        }
        for (int i = 1; i <= 5; i++) {
            theater.addAudience(new AudienceMember(i));
        }
        theater.startPerformance();
    }
}
