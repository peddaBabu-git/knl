package basic_prog_practice;

public class Pojo {
	private int value=365;
	
	public int getvalue() {
		return value;
	}
	
	public void setvalue(int value) {
		this.value=value;
	}

	public static void main(String[] args) {
		Pojo p=new Pojo();
		System.out.println(p.getvalue());
		p.setvalue(200);
		System.out.println(p.getvalue());

	}

}
