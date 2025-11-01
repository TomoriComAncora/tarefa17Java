package com.ebac.tarefa;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Operacao {
    public List<Funcionario> carregarFuncinarioDoArquivo(String caminhoArquivo) {
        List<Funcionario> funcionariosCarregados = new ArrayList<>();

        try(BufferedReader reader = new BufferedReader(new FileReader(caminhoArquivo))){
            String linhaAtual = reader.readLine();
            while (linhaAtual != null){
                String[] partes = linhaAtual.split(",");
                String id = partes[0].trim();
                String nome = partes[1].trim();
                String cargo = partes[2].trim();

                Funcionario func = new Funcionario(id, nome, cargo);
                funcionariosCarregados.add(func);

                linhaAtual = reader.readLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        return funcionariosCarregados;
    }
}
