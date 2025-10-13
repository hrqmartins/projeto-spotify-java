package br.com.fiap.services;

import br.com.fiap.api.Artista;
import se.michaelthelin.spotify.SpotifyApi;
import se.michaelthelin.spotify.model_objects.specification.*;
import java.util.ArrayList;
import java.util.List;

public class SpotifyService {

    private final SpotifyApi spotifyApi;

    /**
     * @param spotifyApi Uma instância da SpotifyApi, já autenticada e com um token de acesso.
     */

    public SpotifyService(SpotifyApi spotifyApi) {
        this.spotifyApi = spotifyApi;
    }

    /**
     * @param nomeDoArtista O nome do artista a ser buscado.
     * @return Um objeto {@link Artista} preenchido com os dados encontrados, ou null se nenhum artista for encontrado.
     * @throws Exception Lança uma exceção se ocorrer um erro durante a comunicação com a API do Spotify.
     */

    public Artista getArtista(String nomeDoArtista) throws Exception {
        // Executa a busca por artistas na API, limitando o resultado a 1.
        Paging<Artist> artistPaging = spotifyApi.searchArtists(nomeDoArtista).limit(1).build().execute();
        Artist[] artistas = artistPaging.getItems();

        // Se a busca não retornar nenhum artista, o método retorna null.
        if (artistas.length == 0) {
            return null;
        }

        // Pega o primeiro artista retornado pela API.
        Artist artistaDaApi = artistas[0];
        Artista artista = new Artista();

        // Preenche o objeto Artista com os dados da API.
        artista.setNome(artistaDaApi.getName());
        artista.setPopularidade(artistaDaApi.getPopularity());

        // Verifica se o artista possui imagens e, em caso afirmativo, define a URL da primeira imagem.
        if (artistaDaApi.getImages().length > 0) {
            artista.setImagemUrl(artistaDaApi.getImages()[0].getUrl());
        }

        // Obtém o ID do artista para buscar seus álbuns.
        String artistaId = artistaDaApi.getId();
        // Busca os 10 primeiros álbuns do artista.
        Paging<AlbumSimplified> albumPaging = spotifyApi.getArtistsAlbums(artistaId).limit(10).build().execute();
        AlbumSimplified[] listaDeAlbuns = albumPaging.getItems();

        // Formata as informações dos álbuns para exibição.
        List<String> albunsFormatados = new ArrayList<>();
        for (AlbumSimplified album : listaDeAlbuns) {
            String albumInfo = String.format(" - [%s] %s (%s)",
                    album.getReleaseDate().substring(0, 4), // Pega apenas o ano de lançamento
                    album.getName(),
                    album.getAlbumType().getType()
            );
            albunsFormatados.add(albumInfo);
        }
        artista.setAlbuns(albunsFormatados);

        return artista;
    }
}