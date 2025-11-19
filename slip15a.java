/*  
Slip 15a  
Q1 Write a Java Program to implement Facade Design Pattern for Home Theater.
*/

import java.util.Scanner;

// Subsystems
class Amplifier {
    public void on() { System.out.println("Amplifier is ON"); }
    public void off() { System.out.println("Amplifier is OFF"); }
    public void setVolume(int level) {
        System.out.println("Amplifier volume set to " + level);
    }
}

class Tuner {
    public void on() { System.out.println("Tuner is ON"); }
    public void off() { System.out.println("Tuner is OFF"); }
}

class DVDPlayer {
    public void on() { System.out.println("DVD Player is ON"); }
    public void off() { System.out.println("DVD Player is OFF"); }
    public void play(String movie) {
        System.out.println("Playing movie: " + movie);
    }
}

class Projector {
    public void on() { System.out.println("Projector is ON"); }
    public void off() { System.out.println("Projector is OFF"); }
    public void wideScreenMode() {
        System.out.println("Projector in widescreen mode");
    }
}

// Facade
class HomeTheaterFacade {
    private Amplifier amp;
    private Tuner tuner;
    private DVDPlayer dvd;
    private Projector projector;

    public HomeTheaterFacade(Amplifier amp, Tuner tuner, DVDPlayer dvd, Projector projector) {
        this.amp = amp;
        this.tuner = tuner;
        this.dvd = dvd;
        this.projector = projector;
    }

    public void watchMovie(String movie) {
        System.out.println("\nGet ready to watch a movie...");
        amp.on();
        amp.setVolume(5);
        tuner.on();
        projector.on();
        projector.wideScreenMode();
        dvd.on();
        dvd.play(movie);
    }

    public void endMovie() {
        System.out.println("\nShutting down movie theater...");
        dvd.off();
        projector.off();
        tuner.off();
        amp.off();
    }
}

// Main Class
public class slip15a {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Amplifier amp = new Amplifier();
        Tuner tuner = new Tuner();
        DVDPlayer dvd = new DVDPlayer();
        Projector projector = new Projector();

        HomeTheaterFacade homeTheater = new HomeTheaterFacade(amp, tuner, dvd, projector);

        while (true) {
            System.out.println("\n--- Home Theater Control ---");
            System.out.println("1. Watch Movie");
            System.out.println("2. End Movie");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter movie name: ");
                    String movie = sc.nextLine();
                    homeTheater.watchMovie(movie);
                    break;

                case 2:
                    homeTheater.endMovie();
                    break;

                case 0:
                    System.out.println("Exiting Home Theater...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
