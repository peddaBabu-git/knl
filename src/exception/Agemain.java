package exception;

public class Agemain{
	public static void main(String[] args) {
		try 											//handling the exception
		{
			InvalidAgeException.validate(15);
		}
		catch(InvalidAgeException e) {
			System.out.println("your age is invalid...!!");
		}
		
	}
}

class InvalidAgeException extends RuntimeException{
	
	public InvalidAgeException(String discription) {
		super(discription);
	}
	
	public static void validate(int age) throws InvalidAgeException {
		if(age<18)
		{
			throw new InvalidAgeException("Age is Invalid...!!");
		}
		else
		{
			System.out.println("Age is valid...!!");
		}
	}
	
}


//			own


//			handle the exception below prog


//public class Agemain {
//
//	public static void main(String[] args) {
//		int age=15;
//		if(age<18)
//		{
//			try
//			{
//				throw new InvalidAgeException("given age is less than 18");
//			}
//			catch(Exception e) {
//				System.out.println("your Age is invalid...!!");
//			}
//		}
//		else
//		{
//			System.out.println("age is updated...!!");
//		}
//
//	}
//}
//
//class InvalidAgeException extends RuntimeException{
//	
//	public InvalidAgeException(String description) {
//		super(description);
//	}
//}