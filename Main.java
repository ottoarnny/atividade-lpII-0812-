public class Main {
    public static void main(String[] args) {
      /*
      Questão 01
      a) Como ressaltado a alteração de dados sensíveis das regras de negócio como o exemplo do saldo da conta ou forçar "erros" no programa.

      b) Utilizar os modificadores de acesso "Protected" ou "Private" se for o caso.
      */

      // exemplo da alternativa c) da Questão 01:

      public class ContaBancaria {
    private double saldoDaConta = 0.0;
    private double valor = 0.0;

    public void depositar(double valor) {
        if (valor > 0) {
            saldo += this.valor;
        }
    }
}
      
      /*
      Questão 02
      a) Utilizando o conceito de HERANÇA ou seja a classe Pessoa seria a classeMãe e as classes Estudante, Professor e Técnico Admnistrativo
      seriam classesFilhas evitando assim a duplicação de código pois as classesFilhas herdariam as caracteristicas reutilizáveis da classeMãe.

      b) Atributos e comportamentos que são comuns entre as classes como no exemplo anterior todas compartilhariam o atributo nome, cpf, idade
      entre outros atributos e comportamentos.

      c) Atributos e comportamentos de funcionamento especifico único para cada classe.
      
      */
    }
}
