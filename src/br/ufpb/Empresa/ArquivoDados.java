package br.ufpb.Empresa;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;


public class ArquivoDados {

    private String nomeArquivo;

    public ArquivoDados(String nomeArquivo) {
        this.nomeArquivo = nomeArquivo;
    }


    public void salvar(ArrayList<Funcionarios> lista) throws IOException {

        try (BufferedWriter writer = new BufferedWriter(
                new FileWriter(nomeArquivo, StandardCharsets.UTF_8))) {

            for (Funcionarios f : lista) {

                String trabalho = "";
                String folga = "";


                if (f.getEscala() != null) {
                    trabalho = String.join(",", f.getEscala().getDiasTrabalho());
                    folga = String.join(",", f.getEscala().getDiasFolga());
                }

                writer.write(f.getNome() + ";" + f.getMatricula() + ";"
                        + f.getSetor() + ";" + trabalho + ";" + folga);
                writer.newLine();
            }
        }
    }


    public ArrayList<Funcionarios> carregar() throws IOException {

        ArrayList<Funcionarios> lista = new ArrayList<>();
        File arquivo = new File(nomeArquivo);

        // Primeira execução: o arquivo ainda não existe, devolve lista vazia
        if (!arquivo.exists()) {
            return lista;
        }

        try (BufferedReader reader = new BufferedReader(
                new FileReader(arquivo, StandardCharsets.UTF_8))) {

            String linha;

            while ((linha = reader.readLine()) != null) {

                if (linha.trim().isEmpty()) {
                    continue; // pula linhas em branco
                }

                String[] partes = linha.split(";", -1);

                if (partes.length < 5) {
                    continue;
                }

                Funcionarios funcionario = new Funcionarios(
                        partes[0].trim(), partes[1].trim(), partes[2].trim());

                ArrayList<String> trabalho = converterDias(partes[3]);
                ArrayList<String> folga = converterDias(partes[4]);

                if (!trabalho.isEmpty() || !folga.isEmpty()) {
                    funcionario.setEscala(new Escala(trabalho, folga));
                }

                if (!lista.contains(funcionario)) {
                    lista.add(funcionario);
                }
            }
        }

        return lista;
    }

    private ArrayList<String> converterDias(String texto) {
        ArrayList<String> dias = new ArrayList<>();

        for (String parte : texto.split(",")) {
            String dia = parte.trim().toLowerCase();

            if (!dia.isEmpty()) {
                dias.add(dia);
            }
        }

        return dias;
    }
}