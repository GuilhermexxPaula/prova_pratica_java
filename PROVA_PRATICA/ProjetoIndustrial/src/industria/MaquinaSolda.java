package industria;

public class MaquinaSolda extends Maquina {
	private String tipoSolda;

	public String getTipoSolda() {
		return tipoSolda;
	}

	public void setTipoSolda(String tipoSolda) {
		if(tipoSolda!=null&& tipoSolda.trim().isEmpty()) {
			this.tipoSolda = tipoSolda;
		}else {
			System.out.println("Está vazio");
		}
		
	}
		
	public void ExibirDadosMaquinaSolda() {
		System.out.println("Nome:"+ getNome());
		System.out.println("Setor:"+ getSetor());
		System.out.println("Status"+ getStatus());
		System.out.println("Tipo de Solda"+ getTipoSolda());
		
	
}
	
}
