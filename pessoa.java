public class pessoa {
    package ClinicaVeterinaria;

    public class Pessoa{
        protected String nome;
        protected int telefone;
        protected String Email;

        public Pessoa(String nome, int telefone, String email){
            this.nome = nome;
            this.telefone = telefone;
            this.Email = email;
        }

public void exibirInformacoes(){
        System.out.println("Nome:" +nome);
        System.out.println("Telefone:" + telefone);
        System.out.println("Email:" + Email);
       }     
      }
    }
