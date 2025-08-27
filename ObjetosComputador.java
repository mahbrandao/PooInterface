package interface_aula1;

public class ObjetosComputador {

	public static void main(String[] args) {

		Computador objetoGamer1 = new Gamer();
		Computador objetoGamer2 = new Gamer();
		Computador objetoGamer3 = new Gamer();

		Computador objetoHome1 = new Home();
		Computador objetoHome2 = new Home();
		Computador objetoHome3 = new Home();

		System.out.println("Computador Gamer 1");
		objetoGamer1.carregarSistema();

		System.out.println("     ");

		System.out.println("Computador Gamer 2");
		objetoGamer2.desligar();

		System.out.println("     ");

		System.out.println("Computador Gamer 3");
		objetoGamer3.ligar();
		objetoGamer3.carregarSistema();

		// Computador Home
		System.out.println("     ");

		System.out.println("Computador Home 1");
		objetoGamer1.desligar();

		System.out.println("     ");

		System.out.println("Computador Home 2");
		objetoGamer2.desligar();

		System.out.println("     ");

		System.out.println("Computador Home 3");
		objetoGamer3.ligar();
		objetoGamer3.carregarSistema();

	}

}
