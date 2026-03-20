package com.mycompany.projetoyoutube;

public class ProjetoYoutube {

    public static void main(String[] args) {
    Video v[] = new Video[3]; 
    v[0] = new Video("Aula 1 de POO");
    v[1] = new Video("Aula 12 de php");
    v[2] = new Video("Aula 10 de html");
    
    Crianca c[] = new Crianca[2];
    c[0] = new Crianca("Jubileu", 13, "M", "Juba");
    c[1] = new Crianca("Creuza", 12, "F", "Creuzita");
    
    Visualizacao vis[] = new Visualizacao[5];
    vis[0] = new Visualizacao(c[0], v[2]);
    vis[0].avaliar();
        System.out.println(vis[0].toString());
        
     
    
    }
}
