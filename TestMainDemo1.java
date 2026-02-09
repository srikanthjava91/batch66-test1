class TestMainDemo1{

public static void main(String[] args){
	System.out.println("main method started !");
	
	/*System.out.println(args[0]);
	System.out.println(args[1]);
	System.out.println(args[2]);
	System.out.println(args[3]); **/
	
	for(String arg:args){
		System.out.println(arg);
	}
}
}