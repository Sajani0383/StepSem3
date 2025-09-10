public class StringPerformanceDemo{
	public static void main(String[] args){
		int iterations =5000;
		String text="Java";
		System.out.println("=== PERFORMANCE TEST ===");
		System.out.println("Iterations: "+iterations);
		long start=System.currentTimeMillis();
		String result ="";
		for(int i=0;i<iterations;i++){
			result+=text;
		}
		long stringTime=System.currentTimeMillis()-start;
		start=System.currentTimeMillis();
		StringBuilder sbf=new StringBuilder();
		for(int i=0;i<iterations;i++){
			sbf.append(text);
		}
		long sbfTime=System.currentTimeMillis()-start;
		System.out.println("String (+) : "+stringTime+" ms");
		System.out.println("StringBuilder :"+sbTime+" ms");
		System.out.println("StringBuffer :"+sbfTime+" ms");
	}
}