package br.com.etechoracio.playLivros.model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Avaliacao {
    float estrela;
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
        System.out.println(estrela + "estrelas" + titulo);
        System.out.println("Avaliado em" + obterDataPorExtenso());
        System.out.println(comentario);
    }
}
