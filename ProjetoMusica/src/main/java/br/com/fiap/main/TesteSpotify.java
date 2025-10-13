package br.com.fiap.main;

import br.com.fiap.api.Artista;
import br.com.fiap.auth.SpotifyAuth;
import br.com.fiap.services.SpotifyService;
import se.michaelthelin.spotify.SpotifyApi;
import javax.swing.JOptionPane;

public class TesteSpotify {

    /**
     * @throws Exception Propaga exceções que podem ocorrer durante a chamada à API do Spotify.
     */

    public static void main(String[] args) throws Exception {
        // Autentica na API do Spotify para obter um token de acesso.
        SpotifyApi spotifyApi = SpotifyAuth.authenticate();

        // Cria uma instância do nosso serviço, passando a API autenticada.
        SpotifyService spotifyService = new SpotifyService(spotifyApi);
        int resposta;

        // Inicia um loop para permitir que o usuário faça várias buscas.
        do {
            // Pede ao usuário para digitar o nome de um artista.
            String nomeArtista = JOptionPane.showInputDialog("Digite o nome de um artista para buscar:");

            // Se o usuário cancelar a caixa de diálogo, o programa termina.
            if (nomeArtista == null) break;

            // Verifica se o usuário digitou algo.
            if (!nomeArtista.trim().isEmpty()) {
                // Chama o serviço para buscar os dados do artista.
                Artista artista = spotifyService.getArtista(nomeArtista);

                // Se um artista for encontrado, imprime seus dados no console.
                if (artista != null) {
                    System.out.println(artista);
                } else {
                    System.out.println("Nenhum artista encontrado com o nome '" + nomeArtista + "'");
                }
            } else {
                // Informa ao usuário que o nome não pode estar vazio.
                JOptionPane.showMessageDialog(null, "Por favor, digite um nome para a busca.");
            }

            // Pergunta ao usuário se deseja fazer outra busca.
            resposta = JOptionPane.showConfirmDialog(null, "Deseja buscar outro artista?", "Continuar?", JOptionPane.YES_NO_OPTION);
        } while (resposta == JOptionPane.YES_OPTION);

        System.out.println("Programa finalizado.");
    }
}