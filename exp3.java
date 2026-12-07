class parent{
	void fun(){
		System.out.println("in parent class ");
	}
}

class child  extends parent{
	void fun(int a){
		System.out.println("in child class");
}
	}

class demo{
	public static void main(String[]args){
		child c = new child();
			c.fun();
			c.fun(10);
}
	}
