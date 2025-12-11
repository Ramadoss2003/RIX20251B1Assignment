import java.util.Stack;

public class ReversePolish_Notation {
	public static int solve(String []tokens) {
		Stack<Integer> stack = new Stack<Integer>();
		
		for(String token : tokens) {
			if(token.equals("+") || token.equals("-") || token.equals("*") || token.equals("/")) {
				int b = stack.pop();    
				int a = stack.pop();
				
				switch (token) {
				case "+": {
					stack.push(a+b);
					break;
				}
				case "-":{
					stack.push(a-b);
					break;
				}
				case "*":{
					stack.push(a*b);
					break;
				}
				case "/":{
					stack.push(a/b);
					break;
				}
				default:
					System.out.println("Invalid input");
				}
			}else {
				stack.push(Integer.parseInt(token));
			}
		}
		return stack.pop();
	}

	public static void main(String[] args) {
		String [] tokens = {"2","1","+","3","*"};
		int result = solve(tokens);
		System.out.println("Result : "+result);

	}

}
