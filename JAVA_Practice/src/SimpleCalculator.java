import java.util.Scanner;

public class SimpleCalculator {

	public static void main(String[] args)
		throws AddZeroException, SubtractZeroException, OutOfRangeException {
		Scanner scr = new Scanner(System.in);
		String line = scr.nextLine();
		scr.close();
		int a, b, res;
		boolean isPlus;
		
		try {
			if (line.contains("+")) {
				isPlus = true;
				String[] parts = line.split("\\+", 2);
				if (parts[0].equals("0") || parts[1].equals("0")) {
					throw new AddZeroException();
				}
				try {
					a = Integer.parseInt(parts[0]);
					b = Integer.parseInt(parts[1]);
				} catch (NumberFormatException e) {
					throw new OutOfRangeException();
				}
			} else {
				isPlus = false;
				String[] parts = line.split("-", 2);
				if (parts[0].equals("0") || parts[1].equals("0")) {
					throw new SubtractZeroException();
				}
				try {
					a = Integer.parseInt(parts[0]);
					b = Integer.parseInt(parts[1]);
				} catch (NumberFormatException e) {
					throw new OutOfRangeException();
				}
			}
			res = isPlus ? a + b : a - b;
			if (res < 0 || res > 1000 || a < 0 || a > 1000 || b < 0 || b > 1000) {
				throw new OutOfRangeException();
			}
			System.out.println(res);
			
		} catch (AddZeroException e) {
			System.out.println("AddZeroException");
		} catch (SubtractZeroException e) {
			System.out.println("SubtractZeroException");
		} catch (OutOfRangeException e) {
			System.out.println("OutOfRangeException");
		}
		
	}
	
	private static final class AddZeroException extends Exception {
		private static final long serialVersionUID = 1L;
		public AddZeroException() {super("AddZeroException");}
	}
	
	private static final class SubtractZeroException extends Exception {
		private static final long serialVersionUID = 1L;
		public SubtractZeroException() {super("SubtractZeroException");}
	}
	
	private static final class OutOfRangeException extends Exception {
		private static final long serialVersionUID = 1L;
		public OutOfRangeException() {super("OutOfRangeException");}
	}
}
