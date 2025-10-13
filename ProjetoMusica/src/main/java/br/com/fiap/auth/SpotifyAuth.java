package br.com.fiap.auth;

import se.michaelthelin.spotify.SpotifyApi;
import se.michaelthelin.spotify.model_objects.credentials.ClientCredentials;
import se.michaelthelin.spotify.requests.authorization.client_credentials.ClientCredentialsRequest;

public class SpotifyAuth {

    // IMPORTANTE: Insira suas credenciais aqui.
    private static final String clientId = "SEU_CLIENT_ID_AQUI";
    private static final String clientSecret = "SEU_CLIENT_SECRET_AQUI";

    /**
     * Tenta autenticar na API do Spotify.
     @return Uma instância de SpotifyApi autenticada.
     @throws Exception Se ocorrer qualquer erro durante o processo de autenticação
     */

    public static SpotifyApi authenticate() throws Exception {
        System.out.println("Iniciando autenticação com a API...");

        SpotifyApi spotifyApi = new SpotifyApi.Builder()
                .setClientId(clientId)
                .setClientSecret(clientSecret)
                .build();

        ClientCredentialsRequest credentialsRequest = spotifyApi.clientCredentials().build();
        final ClientCredentials credentials = credentialsRequest.executeAsync().join();
        spotifyApi.setAccessToken(credentials.getAccessToken());

        System.out.println("Autenticação bem-sucedida!");
        return spotifyApi;
    }
}