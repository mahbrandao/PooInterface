package interface_aula1;

public class ObjetosVeiculo {

	public static void main(String[] args) {

		Ferrari objetoFerrari1 = new Ferrari();
		Ferrari objetoFerrari2 = new Ferrari();

		objetoFerrari1.acelerar();
		objetoFerrari1.desligar();
		objetoFerrari1.engatar();
		objetoFerrari1.frear();
		objetoFerrari1.ligar();
		objetoFerrari1.manobrar();

		System.out.println("    ");

		objetoFerrari2.acelerar();
		objetoFerrari2.desligar();
		objetoFerrari2.engatar();
		objetoFerrari2.frear();
		objetoFerrari2.ligar();
		objetoFerrari2.manobrar();

	}

}
