package designpatterns.structural.flyweight.before;

import java.util.List;
import java.util.ArrayList;

public class Client {
		public static void main(String args[]) {
				List<Bullet> bullets = new ArrayList<>();
				
				for(int i =0; i<20000; i++) {
					Bullet bullet = new Bullet();
					bullets.add(bullet);
				}
		}
}
