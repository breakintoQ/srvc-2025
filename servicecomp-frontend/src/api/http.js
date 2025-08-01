import axios from 'axios'

const api = axios.create({
  baseURL: 'http://gateway-new.servicecomp.com:32530',
  headers: {
    'Content-Type': 'application/json'
  }
})

export default api
