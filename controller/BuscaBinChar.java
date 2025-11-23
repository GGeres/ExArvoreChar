package controller;

import lib.gjgeres.ArvoreChar.ArvoreChar;

public class BuscaBinChar {
	public BuscaBinChar() {
		super();
	}
	ArvoreChar arvore = new ArvoreChar();
	
	public void InserirDados(char [] vetor) {
		for(char i : vetor) {
			arvore.insert(i);
		}	
	}
	
	public void RemoverDados(char i) {
		try {
			arvore.remove(i);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public void MostrarDados() {
		try {
			arvore.prefixSearch();
			System.out.println(" ");
			System.out.println("===================================================================================");
			System.out.println(" ");
			arvore.infixSearch();
			System.out.println(" ");
			System.out.println("===================================================================================");
			System.out.println(" ");
			arvore.postfixSearch();
			System.out.println(" ");
			System.out.println("===================================================================================");
			System.out.println(" ");
		} catch (Exception e) {
			// TODO: handle exception
		}
	}
}
