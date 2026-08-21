/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.tabelahash;

/**
 *
 * @author john
 */
import java.util.ArrayList;

  

    public class TabelaHashEncadeada_9 {

 static class TabelaHashEncadeamento {
        private ArrayList<Aluno>[] tabela;

        @SuppressWarnings("unchecked")
        public TabelaHashEncadeamento(int tamanho) {
            
            this.tabela = new ArrayList[tamanho];
        }

        public int hash(int chave) {
            return chave % this.tabela.length; 
        }

        public void put(int chave, Aluno valor) {
            int hash = this.hash(chave);
            ArrayList<Aluno> alunos = this.tabela[hash];

            if (alunos == null) {
                alunos = new ArrayList<Aluno>();
                alunos.add(valor);
                this.tabela[hash] = alunos;
            } else {
                for (int i = 0; i < alunos.size(); i++) {
                    if (alunos.get(i).getMatricula() == chave) {
                        alunos.set(i, valor); 
                        return;
                    }
                }
                alunos.add(valor); 
            }
            imprimir(); 
        }

        public Aluno get(int chave) {
            int hash = this.hash(chave);
            ArrayList<Aluno> alunos = this.tabela[hash];
            
            if (alunos == null) {
                return null;
            }
            for (Aluno aluno : alunos) {
                if (aluno.getMatricula() == chave) {
                    return aluno;
                }
            }
        
            return null;
        }

        public Aluno remove(int chave) {
            int hash = this.hash(chave);
            ArrayList<Aluno> alunos = this.tabela[hash];
            
            if (alunos != null) {
                for (Aluno atual : alunos) {
                    if (atual.getMatricula() == chave) {
                        alunos.remove(atual); 
                        return atual;
                    }
                }
            }
            return null;
        }

        public void imprimir() {
            for (int i = 0; i < tabela.length; i++) {
                System.out.print("[" + i + "] -> ");
                if (tabela[i] != null) {
                    for (Aluno a : tabela[i]) {
                        System.out.print(a.getMatricula() + " -> ");
                    }
                }
                System.out.println("null");
            }
            System.out.println("-------------------------");
        }
    }

    public static void main(String[] args) {
        TabelaHashEncadeamento th = new TabelaHashEncadeamento(8); 

        
        int[] matriculas = {52, 45, 64, 34, 69, 11, 10, 3, 6, 2};
        for (int mat : matriculas) {
            System.out.println("Inserindo matrícula " + mat + ":");
            th.put(mat, new Aluno(mat, "Aluno " + mat));
        }

       
        Aluno b = th.get(45);
        System.out.println("Busca por 45: " + (b != null ? "Encontrado (" + b.getNome() + ")" : "Não encontrado"));

        
        Aluno c = th.get(75);
        System.out.println("Busca por 75: " + (c != null ? "Encontrado" : "Não encontrado"));

        System.out.println("\nRemovendo matrícula 11...");
        th.remove(11);
        th.imprimir();
    }
}