class parent{
	void fun(){	
	System.out.println("in parent fun");
	}
}

class child extends parent{
	int fun(){
	System.out.println("in child fun");
		return 0 ;
	}
}

class demo{
	public static void main(String[]args){
		child c = new child();
			c.fun();
}
	}

//error: fun() in child cannot override fun() in parent