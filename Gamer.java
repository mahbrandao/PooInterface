package interface_aula1;

public class Gamer implements Computador {

	@Override
	public void ligar() {
		System.out.println("Ligando");
	}

	public void reiniciar() {
		System.out.println("Reiniciando");
	}

	public void desligar() {
		System.out.println("Desligando");
	}

	public void carregarSistema() {
		System.out.println("Carregando sistema");
	}
}