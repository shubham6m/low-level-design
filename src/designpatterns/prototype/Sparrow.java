package designpatterns.prototype;

import java.util.concurrent.Flow.Publisher;

public class Sparrow extends Bird{
	private String legSize;
	
	public Sparrow() {}
	
	// constructor for copying objects
	public Sparrow(Sparrow old) {
		super(old);
		this.legSize = old.legSize;
	}
	
	@Override
	public Sparrow clone() {
		return new Sparrow(this);
	}

	public void setLegSize(String legSize) {
		this.legSize = legSize;
	}

}
