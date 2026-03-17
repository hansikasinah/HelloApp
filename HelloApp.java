public class HelloApp {
    public static void main(String[] args){
		Sample Code for HelloApp UC5:
		StringBuilder nameBuilder = new StringBuilder();
		for (String name : args){
			if (!first) {
				nameBuilder.append(",");
			}
			name= nameBuilder.toString();
			first = false;
		}
    }
}