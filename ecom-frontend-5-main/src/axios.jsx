import axios from "axios";
const API_URL = import.meta.env.VITE_API_URL;

const API = axios.create({
  baseURL: `${API_URL}`,
  //baseURL: `{/api`,
});
delete API.defaults.headers.common["Authorization"];
export default API;
