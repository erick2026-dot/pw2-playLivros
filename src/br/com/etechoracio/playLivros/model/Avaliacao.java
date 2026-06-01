package br.com.etechoracio.playLivros.model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Avaliacao {
    int estrelas;
    String titulo;
    public String comentario;
    LocalDate data;
    public Usuario usuario;
    boolean aprovacao;

    public String obterDataPorExtenso(){
        DateTimeFormatter formatador = DateTimeFormatter.ofPattern("d 'de' MMMM 'de' yyyy");
        String resultado = formatador.format(data);
        return resultado;
    }

    public void exibir(){
        System.out.println("   ");
        System.out.println(usuario.nome);
        System.out.println(estrelas + "estrelas" + titulo);
        System.out.println("Avaliado em" + obterDataPorExtenso());
        System.out.println(comentario);
    }

    public void adicionar(int nota, String titulo, String comentario){
        this.estrelas = nota;
        this.titulo = titulo;
        this.comentario = comentario;
    }
}
