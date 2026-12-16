package com.aularevisao.caixa;


public class Caixa<T> {

	private T conteudo;

	public void guardar(T conteudo) {
		this.conteudo = conteudo;
	}

	public T retirar() {
		T conteudoRetirado = conteudo;
		conteudo = null;
		return conteudoRetirado;
	}

	public boolean estaVazia() {
		return conteudo == null;
	}
}

