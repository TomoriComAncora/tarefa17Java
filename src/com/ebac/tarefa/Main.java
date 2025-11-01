package com.ebac.tarefa;

import java.util.List;

public class Main {
  public static void main(String[] args) {
    ArquivoXML arquivoXML = new ArquivoXML();
    Operacao operacao = new Operacao();
    List<Funcionario> funcionarios =
        operacao.carregarFuncinarioDoArquivo(Caminho.CAMINHO_DO_ARQUIVO);

    if (funcionarios.isEmpty()) {
      System.out.println("Nenhum funcionário carregado.");
    } else {
      arquivoXML.gerarXML(funcionarios, Caminho.CAMINHO_DO_ARQUIVO_XML);
      System.out.println("Processo concluído.");
    }

    for (Funcionario func : funcionarios) {
      System.out.println(func);
    }
  }
}
