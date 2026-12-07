class parent{
 	void property(){
	System.out.println("10 acre ");
}
	}

class child extends parent{
	void education(){
	System.out.println("B tech");
	}
	void property(){
	System.out.println("1 acre ");
}
	}

class demo{
	public static void main(String[]args){
		child c = new child();
			c.education();
			c.property();
}
	}
