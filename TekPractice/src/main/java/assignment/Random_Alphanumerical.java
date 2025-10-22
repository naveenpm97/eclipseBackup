package assignment;

public class Random_Alphanumerical {

	public static void main(String[] args) {
		int len = 20;
		String alpha = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789abcdefghijklmnopqrstuvwxyz";
		String sb = new String();
		for(int i=0;i<len;i++) {
		int index = (int)(alpha.length()*Math.random());  // Math.random() gives value in range above 0.0 and below 1.0
		sb=sb+alpha.charAt(index);
	}
		System.out.println(sb);
	}
}
