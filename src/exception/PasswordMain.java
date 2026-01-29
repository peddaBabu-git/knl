package exception;

public class PasswordMain {

	public static void main(String[] args) {
		try									//handle the exception...
		{
		WeakPasswordException.checkpassword("Rajabhaiyt1");
		}
		catch(WeakPasswordException e) {
			System.out.println("your password is too week...!!");
		}

	}
}

class WeakPasswordException extends RuntimeException{
	
	public WeakPasswordException(String dis) {
		super(dis);
	}
	
	public static void checkpassword(String pass) throws WeakPasswordException
	{
		int count=0;
		for(int i=0;i<=pass.length()-1;i++)
		{
			char ch=pass.charAt(i);
			
			if(ch>='0' && ch<='9') 
			{
			count++;
			}
		}
		if(pass.length()<8 || count==0)
		{
			throw new WeakPasswordException("Password is too Week...!!");
		}
		else
		{
			System.out.println("Password is accepted...!!");
		}
	}
}





