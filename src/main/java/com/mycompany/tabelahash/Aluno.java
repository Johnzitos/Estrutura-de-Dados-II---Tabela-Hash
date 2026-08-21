/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tabelahash;

/**
 *
 * @author john
 */
public class Aluno {
    private int matricula;
    private String nome;
            
            public Aluno(int matricula, String nome){
           this.matricula = matricula;
           this.nome = nome;
 
           
 }

    /**
     * @return the matricula
     */
    public int getMatricula() {
        return matricula;
    }

    /**
     * @return the nome
     */
    public String getNome() {
        return nome;
    }
    
    @Override
    public String toString(){
        return String.valueOf(matricula);
        
    }
}
