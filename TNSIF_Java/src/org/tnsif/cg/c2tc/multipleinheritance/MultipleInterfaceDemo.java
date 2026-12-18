package org.tnsif.cg.c2tc.multipleinheritance;
interface Camera{
	void takePhoto();
}
interface MusicPlayer{
	void playMusic();
}
class SmartPhone implements Camera,MusicPlayer{

	@Override
	public void playMusic() {
		System.out.println("Playing a music with the smart phone ");
	}

	@Override
	public void takePhoto() {
		System.out.println("Taking a photo  with the smart phone camera");

	}
	
}
public class MultipleInterfaceDemo {

	public static void main(String[] args) {
		SmartPhone smart=new SmartPhone();
		smart.takePhoto();
		smart.playMusic();

	}

}
