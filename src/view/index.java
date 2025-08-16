package view;
import controller.indexController;
public class index {

	public static void main(String[] args) {
		indexController index = new indexController();
		
		int a = 5;
		int b = 2;
		int r = index.restoDivisao(a, b);
		System.out.println("Resto da dvisão: " + r);

	}

}
