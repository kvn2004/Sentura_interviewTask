import axios from "axios"

const API = "http://localhost:8080/api/countries"

export const getCountries = () => axios.get(API)

export const searchCountries = (q) =>
  axios.get(`${API}/search?q=${q}`)