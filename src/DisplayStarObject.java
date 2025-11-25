import java.awt.Color;
import java.util.Vector;

public class DisplayStarObject extends MyFrame2{
	
	public static void main(String[] args) {
		MyFrame2 f=new  DisplayStarObject();
	}
	
	int n=37025447%5;
	int time=200;
	
	public void run() {
		bgColor = Color.black;
		Vector<Star> star=new Vector<Star>();
		
		for(int i=0; i<time; i++) {
			clear();
			if(i%5==0) {
				int vx = (int)(Math.random()*10);
				int vy = (int)(Math.random()*10);
				star.add(new Star(30+10*n ,50 ,vx ,vy ,10));
			}
			for(int j=0; j<star.size(); j++) {
				setColor(255, 255, 0);
				star.get(j).draw(this);
				star.get(j).move();
			}
			
			sleep(0.1);
		}
	}
	
}
