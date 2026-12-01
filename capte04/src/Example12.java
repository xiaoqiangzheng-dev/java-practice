interface Playable1{
    void play();
}
class Recordable1 {
    void record(){
        System.out.println("具有录制功能");
    }
}
class AudioPlayer1 extends Recordable1 implements Playable1 {
    @Override
    public void play() {
        System.out.println("音频播放器具有播放音乐的功能");
    }
    @Override
    public void record() {
        System.out.println("音频播放器具有录制音乐的功能");
    }
}
public class Example12 {
    public static void main(String[] args){
        AudioPlayer1 audioPlayer1 = new AudioPlayer1();
        audioPlayer1.play();
        audioPlayer1.record();
    }
}
