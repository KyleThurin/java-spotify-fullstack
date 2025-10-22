package com.techelevator.controller;


import se.michaelthelin.spotify.model_objects.specification.Artist;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import com.techelevator.service.SpotifyService;



@CrossOrigin
@RestController
@PreAuthorize("isAuthenticated()")
@RequestMapping( path = "/spotify")
public class SpotifyController {

    SpotifyService service;

    public SpotifyController(SpotifyService service) {
        this.service = service;
    }

    @RequestMapping( path = "/{artistName}", method = RequestMethod.GET)
    public Artist getArtistByArtistName(@PathVariable String artistName){
        return service.getArtist(artistName);
    }
}
