package code.java.advanced.lambda.method.reference;

public class MethodReferenceDemo {

	public static void main(String[] args) {
		
		
//		Finder finder = new Myfinder();
//		String text = "Welcome to Cambodia";
//		int index = finder.find(text, "to");
//		System.out.println(index);
		
		
//		// static method reference
//		Finder finder2 = Findtext::getIndexfromString;
//		int indexfound = finder2.find("dara is a student", "is");
//		System.out.println(indexfound);
//		
//		Finder finder3 = (t1,t2)-> t1.indexOf(t2);
//		int index1 = finder3.find("sieng", "e");
//		System.out.println(index1);
//		
		
//		//=========instance method
//		Myfinder myfinder = new Myfinder();
//		Finder finderNew = myfinder::find;
//		System.out.println(finderNew.find("test","e"));
//		
//		
//		Myprinter myprinter = s -> System.out.println(s);
//		myprinter.print("sieng");
////		
////		// or we call do this also
////		
//		Myprinter myprinter2 = System.out :: println ;
//		myprinter2.print("siengsweetheart");
		
		
		
		//parameter method reference
		
		Finder finder = String::indexOf;
		int result = finder.find("good student", "s");
		System.out.println(result);
		
		
		}

}
