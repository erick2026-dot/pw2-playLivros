package br.com.etechoracio.playLivros.test;
import br.com.etechoracio.playLivros.enums.VersaoEnum;

import java.time.LocalDate;
import java.time.LocalTime;

public class Livro {
    public String titulo;
    public String autor;
    public LocalTime duracao;
    public String resumo;
    public double preco;
    public String editora;
    public String narrador;
    public VersaoEnum versao;

    public String obterDisponibilidade(){
        if(dataLancamento.isAfter(LocalDate.now()));{
            return "Em pré-venda";
        }else{
            return "Disponível";
        }
    }
    resultado = obterDisponibilidade();

    public void exibir(){
        System.out.println("-------------------------------");
        System.out.println("Título: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("Narrador: " + narrador);
        System.out.println("Editora: " + editora);
        System.out.println("Disponibilidade: "  + obterDisponibilidade());
    }
}
