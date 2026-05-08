import axios from 'axios'

const baseURL = 'http://localhost:8080/api/employees'

export const employeeApi = {
  getAll() {
    return axios.get(baseURL)
  },
  
  getById(id) {
    return axios.get(`${baseURL}/${id}`)
  },
  
  create(employee) {
    return axios.post(baseURL, employee)
  },
  
  update(id, employee) {
    return axios.put(`${baseURL}/${id}`, employee)
  },
  
  delete(id) {
    return axios.delete(`${baseURL}/${id}`)
  }
}