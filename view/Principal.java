package view;

import controller.BuscaBinChar;

public class Principal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		char[] vet =   {'M', 'F', 'S', 'D', 'J', 'P', 'U', 'A', 'E', 'H', 'Q', 'T', 'W', 'K'} ;
		
		
		BuscaBinChar busca = new BuscaBinChar();	
		for(var i: vet) {
			busca.InserirDados(vet);
		}
		
		busca.MostrarDados();
		busca.RemoverDados('F');
		busca.RemoverDados('U');
		busca.MostrarDados();
	}

}
