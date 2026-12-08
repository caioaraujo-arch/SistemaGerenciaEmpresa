package br.ufpb.Empresa;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class ArquivoDados {

    private String nomeArquivo;

    public ArquivoDados(String nomeArquivo) {
        this.nomeArquivo = nomeArquivo;
    }

    public void salvar(ArrayList<Funcionarios> funcionarios) throws IOException {

        try (BufferedWriter escritor = new BufferedWriter(new FileWriter(nomeArquivo))) {

            for (Funcionarios f : funcionarios) {

                String trabalho = "";
                String folga = "";

                if (f.getEscala() != null) {
                    trabalho = String.join(",", f.getEscala().getDiasTrabalho());
                    folga = String.join(",", f.getEscala().getDiasFolga());
                }

                escritor.write(f.getNome() + ";" + f.getMatricula() + ";"
                        + f.getSetor() + ";" + trabalho + ";" + folga);

                escritor.newLine();
            }
        }
    }

    public ArrayList<Funcionarios> carregar() throws IOException {

        ArrayList<Funcionarios> funcionarios = new ArrayList<>();
        File arquivo = new File(nomeArquivo);

        if (!arquivo.exists()) {
            return funcionarios;
        }

        try (BufferedReader leitor = new BufferedReader(new FileReader(nomeArquivo))) {

            String linha;

            while ((linha = leitor.readLine()) != null) {

                String[] dados = linha.split(";", -1);

                if (dados.length == 5) {

                    Funcionarios f = new Funcionarios(
                            dados[0], dados[1], dados[2]);

                    if (!dados[3].isEmpty() || !dados[4].isEmpty()) {

                        ArrayList<String> trabalho = new ArrayList<>();
                        ArrayList<String> folga = new ArrayList<>();

                        for (String dia : dados[3].split(",")) {
                            if (!dia.isEmpty()) {
                                trabalho.add(dia);
                            }
                        }

                        for (String dia : dados[4].split(",")) {
                            if (!dia.isEmpty()) {
                                folga.add(dia);
                            }
                        }

                        f.setEscala(new Escala(trabalho, folga));
                    }

                    funcionarios.add(f);
                }
            }
        }

        return funcionarios;
    }
}