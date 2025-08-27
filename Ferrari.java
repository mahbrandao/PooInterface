package interface_aula1;

public class Ferrari implements Veiculo {

	@Override
	public void ligar() {
		System.out.println("O veículo está ligando");
	}

	@Override
	public void desligar() {
		System.out.println("O veículo foi desligado");
	}

	@Override
	public void manobrar() {
		System.out.println("Manobrando o veículo");
	}

	@Override
	public void engatar() {
		System.out.println("Engatando o veículo");
	}

	@Override
	public void acelerar() {
		System.out.println("Acelerando veículo");
	}

	@Override
	public void frear() {
		System.out.println("Freando veículo");
	}
}
