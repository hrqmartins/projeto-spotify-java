package br.com.fiap.api;

import java.util.List;

public class Artista {

    // Visibilidade, tipo de dado e atributo.
    private String nome;
    private Integer popularidade;
    private String imagemUrl;
    private List<String> albuns;

    // Método Construtor Vazio.
    public Artista() {
    }

    // Método Construtor Cheio.
    public Artista(String nome, Integer popularidade, String imagemUrl, List<String> albuns) {
        this.nome = nome;
        this.popularidade = popularidade;
        this.imagemUrl = imagemUrl;
        this.albuns = albuns;
    }

    // Método Getters e Setters
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Integer getPopularidade() {
        return popularidade;
    }

    public void setPopularidade(Integer popularidade) {
        this.popularidade = popularidade;
    }

    public String getImagemUrl() {
        return imagemUrl;
    }

    public void setImagemUrl(String imagemUrl) {
        this.imagemUrl = imagemUrl;
    }

    public List<String> getAlbuns() {
        return albuns;
    }

    public void setAlbuns(List<String> albuns) {
        this.albuns = albuns;
    }

    // Método ToString.
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("\n\n--- Resultado da Busca ---");
        sb.append("\nArtista Encontrado: ").append(nome);
        sb.append("\nNível de Popularidade: ").append(popularidade);
        sb.append("\nURL da Imagem: ").append(imagemUrl);
        sb.append("\n\n--- Álbuns ---");
        if (albuns != null && !albuns.isEmpty()) {
            for (String album : albuns) {
                sb.append("\n").append(album);
            }
        } else {
            sb.append("\nNenhum álbum encontrado.");
        }
        return sb.toString();
    }
}