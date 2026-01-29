package inner_class;

public class Textmain {

	public static void main(String[] args) {		//pending prog not understand
		

	}
}

class TextEditor{
	private StringBuilder text=new StringBuilder("raju bhai");
	
	void addText(String s) {
		text.append(s);		//concatinating string
	}
	void show() {
		System.out.println("Current : "+text.toString());
	}
	
	class Undo{
		private String previoustext;
		
		public Undo(String previoustext) {
			this.previoustext=text.toString();
		}
		void undo() {
			text.setLength(0);            // clear current text
            text.append(previoustext);    // restore old text
		}
	}
}

















