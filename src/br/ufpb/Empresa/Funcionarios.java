package br.ufpb.Empresa;

public class Funcionarios {


        private String nome;
        private String matricula;
        private String setor;
        private Escala escala;


        public Funcionarios(String nome, String matricula, String setor) {
            this.nome = nome;
            this.matricula = matricula;
            this.setor = setor;
        }
         public Escala getEscala() {
        return escala;
        }

         public void setEscala(Escala escala) {
        this.escala = escala;
        }


        public String getNome() {
            return nome;
        }

        public String getMatricula() {
            return matricula;
        }

        public String getSetor() {
            return setor;
        }


        public void setNome(String nome) {
            this.nome = nome;
        }

        public void setMatricula(String matricula) {
            this.matricula = matricula;
        }

        public void setSetor(String setor) {
            this.setor = setor;
        }

        @Override
        public boolean equals(Object obj) {
            if (obj == null || !(obj instanceof Funcionarios)) {
                return false;
            }

            Funcionarios funcionario = (Funcionarios) obj;

            return matricula.equals(funcionario.matricula);
        }

        @Override
        public int hashCode() {
            return matricula.hashCode();
        }


}
