class parent{
	static void fun(){
	System.out.println("in parent fun");
	}
}
class child extends parent{
	static void fun(){
	System.out.println("in child fun");
}
	}

class demo{
	public static void main(String[]args){
		child c = new child();
			c.fun();
}
	}
