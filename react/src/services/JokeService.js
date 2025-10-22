import axios from 'axios'

const http = axios.create({
    baseURL: 'https://icanhazdadjoke.com'
});

const header = {
    headers: {'Accept' : 'application/json'}
}

export default {
    getJoke(){
        return http.get('', header);
    }
}