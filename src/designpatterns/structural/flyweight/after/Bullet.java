package designpatterns.structural.flyweight.after;

public class Bullet {
	
		private double radius;
		private double weight;
		private byte[] image;
		private long user_id;
		private BulletType bulletType;
		
		public BulletType getBulletType() {
			return bulletType;
		}
		public void setBulletType(BulletType bulletType) {
			this.bulletType = bulletType;
		}
		public double getRadius() {
			return radius;
		}
		public double getWeight() {
			return weight;
		}
		public byte[] getImage() {
			return image;
		}
		public long getUser_id() {
			return user_id;
		}
		public void setRadius(double radius) {
			this.radius = radius;
		}
		public void setWeight(double weight) {
			this.weight = weight;
		}
		public void setImage(byte[] image) {
			this.image = image;
		}
		public void setUser_id(long user_id) {
			this.user_id = user_id;
		}
}
