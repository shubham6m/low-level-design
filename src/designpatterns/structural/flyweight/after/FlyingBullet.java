package designpatterns.structural.flyweight.after;

public class FlyingBullet {
	private double x_coord;
	public double getX_coord() {
		return x_coord;
	}
	public double getY_coord() {
		return y_coord;
	}
	public double getZ_coord() {
		return z_coord;
	}
	public double getSpeed() {
		return speed;
	}
	public BulletStatus getBulletStatus() {
		return bulletStatus;
	}
	public Bullet getBullet() {
		return bullet;
	}
	public void setX_coord(double x_coord) {
		this.x_coord = x_coord;
	}
	public void setY_coord(double y_coord) {
		this.y_coord = y_coord;
	}
	public void setZ_coord(double z_coord) {
		this.z_coord = z_coord;
	}
	public void setSpeed(double speed) {
		this.speed = speed;
	}
	public void setBulletStatus(BulletStatus bulletStatus) {
		this.bulletStatus = bulletStatus;
	}
	public void setBullet(Bullet bullet) {
		this.bullet = bullet;
	}
	private double y_coord;
	private double z_coord;
	private double speed;
	private BulletStatus bulletStatus;
	private Bullet bullet;
}
