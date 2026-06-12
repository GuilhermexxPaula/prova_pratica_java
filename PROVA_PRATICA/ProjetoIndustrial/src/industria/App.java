package industria;

public class App {

	public static void main(String[] args) {
	MaquinaCorte maquinaCorte=new MaquinaCorte();
	
	maquinaCorte.setNome("Cortadora CNC 01");
	maquinaCorte.setSetor("Corte");
	maquinaCorte.setStatus("Em operação");
	maquinaCorte.setNome("Laser");
	
	MaquinaSolda maquinaSolda=new MaquinaSolda();
	maquinaSolda.setNome("Soldadora MIG 02");
	maquinaSolda.setSetor("Soldagem");
	maquinaSolda.setStatus("Disponível");
	maquinaSolda.setTipoSolda("MiG");
	
	maquinaCorte.ExibirDadosMaquinaCorte(); 
	maquinaSolda.ExibirDadosMaquinaSolda();




	}

}
