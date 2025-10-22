import axios from 'axios';

export default {
    getArtist(artistName) {
        return axios.get(`/spotify/${artistName}`);
    }
}