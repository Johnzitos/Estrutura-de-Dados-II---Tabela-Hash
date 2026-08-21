/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package com.mycompany.tabelahash;

/**
 *
 * @author john
 */
public class TabelaHashLinear_10 {

static class TabelaHashLinearT {
        private Aluno[] tabela;
        private int tamanho;
        private double fatorDeCarga;
        
        private static final Aluno APAGADO = new Aluno(Integer.MIN_VALUE, "APAGADO");

        public TabelaHashLinearT() {
            this.tabela = new Aluno[8]; 
            this.tamanho = 0;
            this.fatorDeCarga = 0.75; 
        }

        public int hash(int chave) {
            return chave % this.tabela.length;
        }

        public void put(int chave, Aluno valor) {
           
            if ((double) this.tamanho / this.tabela.length >= this.fatorDeCarga || this.tamanho == this.tabela.length) {
                resize();
            }

            int sondagem = 0;
            int hash;

            while (sondagem < tabela.length) {
                hash = (hash(chave) + sondagem) % tabela.length;
                
                
                if (tabela[hash] == null || tabela[hash].getMatricula() == chave || tabela[hash] == APAGADO) {
                    tabela[hash] = valor;
                    this.tamanho++;
                    System.out.println("Inserindo " + chave + " na posição " + hash + " (Tamanho atual: " + tabela.length + ")");
                    imprimir();
                    return;
                } else {
                    sondagem++; 
                }
            }
            throw new RuntimeException("Tabela Cheia");
        }

        public Aluno get(int chave) {
            int sondagem = 0;
            int hash;

            while (sondagem < tabela.length) {
                hash = (hash(chave) + sondagem) % tabela.length;
                if (tabela[hash] == null) {
                    return null; 
                } else if (tabela[hash].getMatricula() == chave) {
                    return tabela[hash];
                } else {
                    sondagem++;
                }
            }
            return null;
        }

        public Aluno remove(int chave) {
            int sondagem = 0;
            int hash;

            while (sondagem < tabela.length) {
                hash = (hash(chave) + sondagem) % tabela.length;
                if (tabela[hash] == null) {
                    return null;
                } else if (tabela[hash].getMatricula() == chave) {
                    Aluno a = tabela[hash];
                    tabela[hash] = APAGADO; 
                    tamanho--;
                    return a;
                } else {
                    sondagem++;
                }
            }
            return null;
        }

        public void resize() {
            System.out.println("\n>>> FAZENDO RESIZE: Aumentando tabela de " + tabela.length + " para " + (tabela.length * 2));
            Aluno[] tabelaAntiga = this.tabela;
            this.tabela = new Aluno[this.tabela.length * 2]; 
            this.tamanho = 0; 

            for (Aluno aluno : tabelaAntiga) {
                
                if (aluno != null && aluno != APAGADO) {
                    this.put(aluno.getMatricula(), aluno);
                }
            }
            System.out.println("<<< FIM DO RESIZE\n");
        }

        public void imprimir() {
            for (int i = 0; i < tabela.length; i++) {
                if (tabela[i] == null) {
                    System.out.println("[" + i + "] -> NULL");
                } else if (tabela[i] == APAGADO) {
                    System.out.println("[" + i + "] -> APAGADO");
                } else {
                    System.out.println("[" + i + "] -> " + tabela[i].getMatricula());
                }
            }
            System.out.println("-------------------------");
        }
    }

    public static void main(String[] args) {
  
        TabelaHashLinearT th = new TabelaHashLinearT(); 

        
        int[] matriculas = {52, 45, 64, 34, 69, 11, 10, 3, 6, 2};
        for (int mat : matriculas) {
            th.put(mat, new Aluno(mat, "Aluno " + mat));
        }

       
        Aluno b = th.get(45);
        System.out.println("\nBusca por 45: " + (b != null ? "Encontrado (" + b.getNome() + ")" : "Não encontrado"));

        
        Aluno c = th.get(75);
        System.out.println("Busca por 75: " + (c != null ? "Encontrado" : "Não encontrado"));

       
        System.out.println("\nRemovendo matrícula 11...");
        th.remove(11);
        th.imprimir();
    }
}