import JokeService from "../../services/JokeService"
import { useState, useEffect } from 'react';

export default function JokeView(){
    const [joke, setJoke] = useState(null);

    function getJoke() {
        JokeService.getJoke()  
            .then((response) => {
                setJoke(response.data.joke);
            })
    }

    useEffect(() => {
        getJoke();
    }, []);

    return (
        <>
        <h2>Want to hear something Punny???</h2>
        <p>{joke}</p>
        </>
    )
}