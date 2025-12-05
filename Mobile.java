package day2;

public class Mobile {
	
	//methods - actions can be performed in mobile
	//takePhoto, makecall
	//ClassName objectName=new ClassName();
	public void takePhoto() {
		System.out.println("take photo");
	}
	
	public void makeCall(String number) {
		System.out.println(number);

	}

	public static void main(String[] args) {
		Mobile obj=new Mobile();
		obj.takePhoto();
		obj.makeCall("768667");
		
	}

}
