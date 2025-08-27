package interface_aula1;

public class CadeiraAzul implements Cadeira {

	@Override
	public void arrastar() {
		System.out.println("A cadeira está sendo arrastada");
	}

	@Override
	public void levantar() {
		System.out.println("A cadeira está sendo levantada");
	}

	@Override
	public void desmontar() {
		System.out.println("A cadeira está sendo desmontada");
	}

	@Override
	public void encostar() {
		System.out.println("A cadeira está sendo encostada");
	}
}