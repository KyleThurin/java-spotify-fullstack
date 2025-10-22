package com.techelevator.service;


import se.michaelthelin.spotify.requests.authorization.client_credentials.ClientCredentialsRequest;
import se.michaelthelin.spotify.requests.data.search.simplified.SearchArtistsRequest;
import se.michaelthelin.spotify.requests.data.search.simplified.SearchAlbumsRequest;
import se.michaelthelin.spotify.requests.data.artists.GetArtistsTopTracksRequest;
import se.michaelthelin.spotify.model_objects.credentials.ClientCredentials;
import se.michaelthelin.spotify.model_objects.specification.AlbumSimplified;
import se.michaelthelin.spotify.model_objects.specification.Artist;
import se.michaelthelin.spotify.model_objects.specification.Paging;
import se.michaelthelin.spotify.exceptions.SpotifyWebApiException;
import se.michaelthelin.spotify.model_objects.specification.Track;
import se.michaelthelin.spotify.SpotifyApi;

import org.apache.hc.core5.http.ParseException;
import org.springframework.stereotype.Service;
import com.neovisionaries.i18n.CountryCode;

import java.io.FileInputStream;
import java.util.Properties;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.net.URI;

@Service
public class SpotifyService {

    //Declares and initializes private, final constant Strings
    private String CLIENT_ID;
    private String CLIENT_SECRET;
    //private final String API_URL = "https://api.spotify.com/v1/";


    private SpotifyApi spotifyApi;
//    = new SpotifyApi.Builder()
//            .setClientId(CLIENT_ID)
//            .setClientSecret(CLIENT_SECRET)
//            .setRedirectUri(URI.create("http://localhost:9000/login"))
//            .build();

    private ClientCredentialsRequest CLIENT_CREDENTIAL_REQUEST; //spotifyApi.clientCredentials().build();

    public SpotifyService() {

        Properties properties = new Properties();

        try (FileInputStream fis = new FileInputStream(".env")){
            properties.load(fis);

            CLIENT_ID       = properties.getProperty("spotify.client.id");
            CLIENT_SECRET   = properties.getProperty("spotify.client.secret");

            spotifyApi = new SpotifyApi.Builder()
                    .setClientId(CLIENT_ID)
                    .setClientSecret(CLIENT_SECRET)
                    .setRedirectUri(URI.create("http://localhost:9000/login"))
                    .build();

            CLIENT_CREDENTIAL_REQUEST = spotifyApi.clientCredentials().build();

        } catch (IOException e){
            System.out.println(e.getMessage());
        }

        try {
            //Declares a local 'credentials' variable to hold the response from the request
            ClientCredentials credentials = CLIENT_CREDENTIAL_REQUEST.execute();
            spotifyApi.setAccessToken(credentials.getAccessToken());

            // Catches network error, JSON parsing error, or API specific error exceptions that could be thrown
        } catch (IOException | ParseException | SpotifyWebApiException e) {
            System.out.println("Error getting client credentials");
            System.exit(1); // end the program gracefully
        }
    }

    // Method that takes an artist's name (String) and returns an 'Artist' object.
    public Artist getArtist(String artistName) {

        // Prints 'artistName' to the console (for debugging/logging).
        System.out.println(artistName);
        // Declares a local variable to start a search for 'artistName' and builds the request object.
        SearchArtistsRequest searchArtistsRequest = spotifyApi.searchArtists(artistName).build();

        try {
            // Executes the search and stores the result(s) in 'artistPaging'
            final Paging<Artist> artistPaging = searchArtistsRequest.execute();
            // Extracts the *first* artist (the most relevant one) from the 'artistPaging' array of artists
            return artistPaging.getItems()[0];

        } catch (IOException | ParseException | SpotifyWebApiException e) {
            System.out.println("Error: " + e.getMessage());
        }
        return null;
    }

    // Method that takes an artist's ID (String) and returns an array of 'Track' objects (top tracks).
    public Track[] getArtistTracks(String artistId) {

        // A local variable for requesting an artist's top tracks, using 'artistId' and limits the results to the US
        GetArtistsTopTracksRequest getArtistsTopTracksRequest = spotifyApi
                .getArtistsTopTracks(artistId, CountryCode.US)
                .build();

        try {
            // Executes the top tracks request and stores the resulting array of 'Track' objects
            final Track[] tracks = getArtistsTopTracksRequest.execute();
            // Prints the number of tracks returned to the console
            System.out.println("Length: " + tracks.length);
            return tracks;

        } catch (IOException | SpotifyWebApiException | ParseException e) {
            System.out.println("Error: " + e.getMessage());
        }
        return null;
    }
}
