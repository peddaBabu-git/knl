package abstract_and_interface;

public class Interface_test03 {

	public static void main(String[] args) {
		MultiFunctionPrinter m1=new MultiFunctionPrinter("654321");
			m1.printdocument("Circuits", 98);
			m1.scandocument("Maths");
			m1.connectfaxline();
			m1.sendfax("1234", "CVT");
	}
}

interface Printable{
	void printdocument(String documentname, int pages);
	
}

interface Scannable{
	public void scandocument(String documentname);
	
}

interface Faxable{
	public void sendfax(String faxnumber,String documentname);
	
	public void connectfaxline();
	
}

class MultiFunctionPrinter implements Printable, Scannable, Faxable{
	String printerid;
	int pagesprinted;
	int pagesscanned;
	boolean faxlineconnected;
	
	public MultiFunctionPrinter(String printerid) {
		this.printerid=printerid;
		this.pagesprinted=0;
		this.pagesscanned=0;
		this.faxlineconnected=false;	
	}
	
	public void printdocument(String documentname, int pages) {
		pagesprinted=pages;
		System.out.println("printer "+printerid+" printed "+pages+"pages of document "+documentname);
		System.out.println("Total printed : "+pagesprinted);
	}
	
	public void scandocument(String documentname) {
		pagesscanned=pagesscanned+1;
		System.out.println("printer "+printerid+" scanned document "+documentname);
		System.out.println("Total scanned : "+pagesscanned);	
	}
	public void connectfaxline() {
		faxlineconnected=true;
		System.out.println("printer "+printerid+" faxline connected..!!");
	}
	public void sendfax(String faxnumber,String documentname) {
		if(faxlineconnected==true)
		{
			System.out.println("printer "+printerid+" sent document "+documentname+"to fax number "+faxnumber);
		}
		else {
			System.out.println("printer "+printerid+" cannot send fax : fax line connected...!!");
		}
		
	}
	
	
	
}


















