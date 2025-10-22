import { useState } from 'react';
import SpotifyService from '../../services/SpotifyService';

export default function SpotifyView(){
    const [artistName, setArtistName]   = useState('');
    const [artist, setArtist]           = useState(null);

    function handleChange(event) {
        setArtistName(event.target.value);
    }

    function getArtistInfo() {
        SpotifyService.getArtist(artistName)
            .then((response) => {
                setArtist(response.data);
            })
    }
    

    return (
        <>
        <h2>Lets find some music!</h2>
        <label htmlFor="artistName">Artist Name: </label>
        <input type="text" id="search" value={artistName} onChange={handleChange} />
        <button onClick={getArtistInfo}>Get Info!</button>
        <div>
                {artist && (
                    <>
                        <h3>{artist.name}</h3>
                        <h2>Popularity: {artist.popularity}</h2>
                        <h4>Number of Followers: {artist.followers.total}</h4>
                        
                    </>
                )}
            </div>
        </>
    )
}