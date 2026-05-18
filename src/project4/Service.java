// author: William Woodall

package project4;

public class Service {

	private float fee;
	private String name;
	private long code;
	
	public Service(float fee, String name, long code) {
		this.fee = fee;
		this.name = name;
		this.code = code;
	}
	
	public float getFee() {
	      return fee;
	  }

	  public String getName() {
	      return name;
	  }

	  public long getCode() {
	      return code;
	  }
	
}
