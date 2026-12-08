package br.ufpb.Empresa;
import java.util.ArrayList;

public class Escala {

    private ArrayList<String> diasTrabalho;
    private ArrayList<String> diasFolga;

    public Escala(ArrayList<String> diasTrabalho, ArrayList<String> diasFolga) {
        this.diasTrabalho = diasTrabalho;
        this.diasFolga = diasFolga;
        }
        public ArrayList<String> getDiasTrabalho() {
            return diasTrabalho;
        }

        public ArrayList<String> getDiasFolga() {
            return diasFolga;
        }

        public void setDiasTrabalho(ArrayList<String> diasTrabalho) {
            this.diasTrabalho = diasTrabalho;
        }

        public void setDiasFolga(ArrayList<String> diasFolga) {
        this.diasFolga = diasFolga;
    }
}
