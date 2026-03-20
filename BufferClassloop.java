import java.io.*;
public class BufferClassloop{
	public static void main(String args[])throws Exception{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		
		System.out.println("Enter a sentence :");
		String str;
		int charcount=0;
		int wordcount=0;
		int line=0;
		while((str=br.readLine())!=null)
		{
			
			line++;
			charcount+=str.length();
			String words[]=str.trim().split("\\s");
			if(!str.trim().equals("")){
			wordcount+=words.length;
			}
		}
		System.out.println("Total character count:"+charcount);
		System.out.println("Total word count:"+wordcount);
		System.out.println("Total line count:"+line);
		
	}
}