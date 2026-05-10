import java.io.*;
import java.util.Stack;

public class Reverse {
	public static void main(String[] args) throws IOException {
		Stack<String> stack = new Stack<>();
		
		InputStream fis = new FileInputStream("input.txt");
		InputStreamReader isr = new InputStreamReader(fis);
		BufferedReader br = new BufferedReader(isr);
		
		String data;
		while ((data = br.readLine()) != null) {stack.push(data);}
		
		br.close();
		isr.close();
		fis.close();
		
		FileOutputStream fos = new FileOutputStream("output.txt");
		OutputStreamWriter osw = new OutputStreamWriter(fos);
		BufferedWriter bw = new BufferedWriter(osw);
		
		while (!stack.isEmpty()) {
			data = stack.pop();
			bw.write(data);
			if (!stack.isEmpty()) {bw.newLine();}
		}
		bw.flush();
		bw.close();
		osw.close();
		fos.close();
	}
}
