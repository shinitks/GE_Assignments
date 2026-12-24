
interface Phone {

    void call(String number);
}

interface Camera {

    void takePicture();
}

interface MusicPlayer {

    void playMusic(String Song);
}

class Smartphone implements Phone, Camera, MusicPlayer {

    @Override
    public void playMusic(String song) {
        System.out.println("Playing " + song);
    }

    @Override

    public void takePicture() {
        System.out.println("Capturing...");
    }

    @Override
    public void call(String number) {
        System.out.println("Calling " + number);
    }
}

public class InterfaceMultiple {

    public static void main(String[] args) {
        Smartphone sm = new Smartphone();
        Camera cam = sm;
        cam.takePicture();
        sm.call("100");
        sm.playMusic("la la la");
    }

}
