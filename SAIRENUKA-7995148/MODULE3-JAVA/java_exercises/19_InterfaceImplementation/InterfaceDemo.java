// Exercise 19: Interface Implementation
// Objective: Use interfaces in Java.

interface Playable {
    void play();
    default void stop() {
        System.out.println("Stopped playing.");
    }
}

class Guitar implements Playable {
    @Override
    public void play() {
        System.out.println("Guitar: Strumming chords... 🎸");
    }
}

class Piano implements Playable {
    @Override
    public void play() {
        System.out.println("Piano: Playing keys... 🎹");
    }
}

class Drums implements Playable {
    @Override
    public void play() {
        System.out.println("Drums: Beating rhythms... 🥁");
    }
}

public class InterfaceDemo {
    public static void main(String[] args) {
        Playable guitar = new Guitar();
        Playable piano = new Piano();
        Playable drums = new Drums();

        guitar.play();
        piano.play();
        drums.play();

        System.out.println();
        guitar.stop();
    }
}
