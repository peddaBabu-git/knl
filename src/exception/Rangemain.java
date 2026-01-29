package exception;

public class Rangemain {

	public static void main(String[] args) {
		NumberRangeException.checkinRange(50);

	}
}

class NumberRangeException extends RuntimeException {
	public NumberRangeException(String dis)
	{
		super(dis);
	}
	public static void checkinRange(int number) throws NumberRangeException{
		if(number<1 || number>100)
		{
			throw new NumberRangeException("Number out of valid range (1-100): "+number);
		}
		else
		{
			System.out.println("your number is valid : "+number);
		}
	}
	
}