import axios from 'axios';

const API_URL = 'http://localhost:5252/api';

const authService = {
  login: async (username, password) => {
    const response = await axios.post(`${API_URL}/auth/login`, {
      username,
      password,
    });
    return response;
  },

  register: async (username, password, email, role = 'USER') => {
    const response = await axios.post(`${API_URL}/auth/register`, {
      username,
      password,
      email,
      role,
    });
    return response;
  },
};

export default authService;

