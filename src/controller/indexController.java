package controller;

public class indexController {

	public indexController() {
		super();
	}
	
	public int restoDivisao(int a, int b) {
		if (a < b) {
			return a; // Quando o dividendo for menor que o divisor, o que sobra é o resto
		} else {
			return restoDivisao(a - b, b);
		}
	}

}
