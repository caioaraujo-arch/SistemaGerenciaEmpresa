package br.ufpb.Empresa;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;

/**
 * Responsável por salvar e recuperar os funcionários em um arquivo TXT.
 */
public class ArmazenamentoTXT {

    public void salvar(ArrayList<Funcionarios> funcionarios, String nomeArquivo)
            throws IOException {

        Path caminho = Paths.get(nomeArquivo);

        try (BufferedWriter escritor =
                     Files.newBufferedWriter(caminho, StandardCharsets.UTF_8)) {

            for (Funcionarios funcionario : funcionarios) {
                Escala escala = funcionario.getEscala();

                String diasTrabalho = "";
                String diasFolga = "";

                if (escala != null) {
                    diasTrabalho = String.join(",", escala.getDiasTrabalho());
                    diasFolga = String.join(",", escala.getDiasFolga());
                }

                escritor.write(escapar(funcionario.getNome()) + "\t"
                        + escapar(funcionario.getMatricula()) + "\t"
                        + escapar(funcionario.getSetor()) + "\t"
                        + escapar(diasTrabalho) + "\t"
                        + escapar(diasFolga));
                escritor.newLine();
            }
        }
    }

    public ArrayList<Funcionarios> carregar(String nomeArquivo)
            throws IOException {

        ArrayList<Funcionarios> funcionarios = new ArrayList<>();
        Path caminho = Paths.get(nomeArquivo);

        if (!Files.exists(caminho)) {
            return funcionarios;
        }

        try (BufferedReader leitor =
                     Files.newBufferedReader(caminho, StandardCharsets.UTF_8)) {

            String linha;
            int numeroLinha = 0;

            while ((linha = leitor.readLine()) != null) {
                numeroLinha++;

                if (linha.trim().isEmpty()) {
                    continue;
                }

                String[] dados = linha.split("\t", -1);

                if (dados.length != 5) {
                    throw new IOException("Registro inválido na linha " + numeroLinha + ".");
                }

                String nome = desescapar(dados[0]);
                String matricula = desescapar(dados[1]);
                String setor = desescapar(dados[2]);
                String trabalho = desescapar(dados[3]);
                String folga = desescapar(dados[4]);

                Funcionarios funcionario =
                        new Funcionarios(nome, matricula, setor);

                // Se os dois campos estiverem vazios, o funcionário ainda não tem escala.
                if (!trabalho.isEmpty() || !folga.isEmpty()) {
                    ArrayList<String> diasTrabalho = converterDias(trabalho);
                    ArrayList<String> diasFolga = converterDias(folga);
                    funcionario.setEscala(new Escala(diasTrabalho, diasFolga));
                }

                funcionarios.add(funcionario);
            }
        }

        return funcionarios;
    }

    private String escapar(String texto) {
        return texto.replace("\\", "\\\\")
                .replace("\t", "\\t")
                .replace("\n", "\\n")
                .replace("\r", "\\r");
    }

    private String desescapar(String texto) {
        StringBuilder resultado = new StringBuilder();
        boolean escape = false;

        for (int i = 0; i < texto.length(); i++) {
            char caractere = texto.charAt(i);

            if (escape) {
                if (caractere == 't') {
                    resultado.append('\t');
                } else if (caractere == 'n') {
                    resultado.append('\n');
                } else if (caractere == 'r') {
                    resultado.append('\r');
                } else {
                    resultado.append(caractere);
                }
                escape = false;
            } else if (caractere == '\\') {
                escape = true;
            } else {
                resultado.append(caractere);
            }
        }

        if (escape) {
            resultado.append('\\');
        }

        return resultado.toString();
    }

    private ArrayList<String> converterDias(String texto) {
        if (texto.isEmpty()) {
            return new ArrayList<>();
        }

        return new ArrayList<>(Arrays.asList(texto.split(",", -1)));
    }
}
