class parent{
	void marry(){
		System.out.println("ABC");
	}
}

class child extends parent{
		void marry(){
		System.out.println("XYZ");
	}
}

class demo{
	public static void main(String[]args){
		child c = new child();
			c.marry();
}
	}

	