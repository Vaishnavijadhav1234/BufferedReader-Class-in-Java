import java.io.*;
public class BufferClass{
	public static void main(String args[])throws Exception{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		
		System.out.println("Enter a sentence :");
		String str = br.readLine();
		int charcount=str.replace(" ","").length();
		int wordcount=str.split("").length;
		int line=1;
		System.out.println("Total character count:"+charcount);
		System.out.println("Total word count:"+wordcount);
		System.out.println("Total line count:"+line);
		
	}
}