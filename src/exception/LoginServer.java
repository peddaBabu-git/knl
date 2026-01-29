package exception;

public class LoginServer {

	public static void main(String[] args) {
		try
		{
		InvalidUserNameException.login("Raja");
		}
		catch(InvalidUserNameException e) {
			System.out.println("User name cannot be null or empty");
		}

	}
}

class InvalidUserNameException extends RuntimeException{
	
	public InvalidUserNameException(String dis) {
		super(dis);
	}
	
	public static void login(String username) throws InvalidUserNameException
	{
		if(username==null || username.trim().isEmpty())
		{
			throw new InvalidUserNameException("User name cannot be null or empty");
		}
		else
		{
			System.out.println("Welcome "+username);
		}
	}
}