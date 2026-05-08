<template>
  <div class="container">
    <h1>员工管理系统</h1>
    
    <div class="toolbar">
      <button @click="showAddModal = true" class="btn btn-primary">添加员工</button>
    </div>
    
    <table class="table">
      <thead>
        <tr>
          <th>ID</th>
          <th>姓名</th>
          <th>邮箱</th>
          <th>电话</th>
          <th>部门</th>
          <th>职位</th>
          <th>入职日期</th>
          <th>薪资</th>
          <th>操作</th>
        </tr>
      </thead>
      <tbody>
        <tr v-for="employee in employees" :key="employee.id">
          <td>{{ employee.id }}</td>
          <td>{{ employee.name }}</td>
          <td>{{ employee.email }}</td>
          <td>{{ employee.phone }}</td>
          <td>{{ employee.department }}</td>
          <td>{{ employee.position }}</td>
          <td>{{ formatDate(employee.hireDate) }}</td>
          <td>{{ employee.salary }}</td>
          <td>
            <button @click="editEmployee(employee)" class="btn btn-edit">编辑</button>
            <button @click="deleteEmployee(employee.id)" class="btn btn-delete">删除</button>
          </td>
        </tr>
      </tbody>
    </table>
    
    <div v-if="employees.length === 0" class="empty">
      <p>暂无员工数据</p>
    </div>
    
    <div v-if="showAddModal" class="modal-overlay" @click.self="closeModal">
      <div class="modal">
        <h2>{{ isEdit ? '编辑员工' : '添加员工' }}</h2>
        <form @submit.prevent="saveEmployee">
          <div class="form-group">
            <label>姓名</label>
            <input v-model="formData.name" type="text" required />
          </div>
          <div class="form-group">
            <label>邮箱</label>
            <input v-model="formData.email" type="email" required />
          </div>
          <div class="form-group">
            <label>电话</label>
            <input v-model="formData.phone" type="tel" />
          </div>
          <div class="form-group">
            <label>部门</label>
            <input v-model="formData.department" type="text" />
          </div>
          <div class="form-group">
            <label>职位</label>
            <input v-model="formData.position" type="text" />
          </div>
          <div class="form-group">
            <label>入职日期</label>
            <input v-model="formData.hireDate" type="date" />
          </div>
          <div class="form-group">
            <label>薪资</label>
            <input v-model="formData.salary" type="number" step="0.01" />
          </div>
          <div class="form-actions">
            <button type="button" @click="closeModal" class="btn btn-cancel">取消</button>
            <button type="submit" class="btn btn-primary">保存</button>
          </div>
        </form>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted, reactive } from 'vue'
import { employeeApi } from './api/employee'

const employees = ref([])
const showAddModal = ref(false)
const isEdit = ref(false)
const formData = reactive({
  name: '',
  email: '',
  phone: '',
  department: '',
  position: '',
  hireDate: '',
  salary: ''
})

const loadEmployees = async () => {
  try {
    const response = await employeeApi.getAll()
    employees.value = response.data
  } catch (error) {
    console.error('加载员工数据失败:', error)
  }
}

const addEmployee = () => {
  isEdit.value = false
  resetForm()
  showAddModal.value = true
}

const editEmployee = (employee) => {
  isEdit.value = true
  formData.id = employee.id
  formData.name = employee.name
  formData.email = employee.email
  formData.phone = employee.phone
  formData.department = employee.department
  formData.position = employee.position
  formData.hireDate = employee.hireDate
  formData.salary = employee.salary
  showAddModal.value = true
}

const saveEmployee = async () => {
  try {
    if (isEdit.value) {
      await employeeApi.update(formData.id, formData)
    } else {
      await employeeApi.create(formData)
    }
    closeModal()
    await loadEmployees()
  } catch (error) {
    console.error('保存员工失败:', error)
  }
}

const deleteEmployee = async (id) => {
  if (!confirm('确定要删除该员工吗？')) return
  try {
    await employeeApi.delete(id)
    await loadEmployees()
  } catch (error) {
    console.error('删除员工失败:', error)
  }
}

const closeModal = () => {
  showAddModal.value = false
  resetForm()
}

const resetForm = () => {
  delete formData.id
  formData.name = ''
  formData.email = ''
  formData.phone = ''
  formData.department = ''
  formData.position = ''
  formData.hireDate = ''
  formData.salary = ''
}

const formatDate = (date) => {
  if (!date) return ''
  return date
}

onMounted(() => {
  loadEmployees()
})
</script>

<style scoped>
.container {
  max-width: 1200px;
  margin: 0 auto;
  padding: 20px;
}

h1 {
  text-align: center;
  color: #333;
  margin-bottom: 20px;
}

.toolbar {
  margin-bottom: 20px;
  text-align: right;
}

.btn {
  padding: 8px 16px;
  border: none;
  border-radius: 4px;
  cursor: pointer;
  font-size: 14px;
  margin-left: 8px;
}

.btn-primary {
  background-color: #409eff;
  color: white;
}

.btn-primary:hover {
  background-color: #66b1ff;
}

.btn-edit {
  background-color: #67c23a;
  color: white;
}

.btn-edit:hover {
  background-color: #85ce61;
}

.btn-delete {
  background-color: #f56c6c;
  color: white;
}

.btn-delete:hover {
  background-color: #f78989;
}

.btn-cancel {
  background-color: #909399;
  color: white;
}

.btn-cancel:hover {
  background-color: #a6a9ad;
}

.table {
  width: 100%;
  border-collapse: collapse;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);
}

.table th,
.table td {
  padding: 12px;
  text-align: left;
  border-bottom: 1px solid #eee;
}

.table th {
  background-color: #f5f7fa;
  font-weight: 600;
  color: #666;
}

.table tr:hover {
  background-color: #f9f9f9;
}

.empty {
  text-align: center;
  padding: 40px;
  color: #999;
}

.modal-overlay {
  position: fixed;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  background-color: rgba(0, 0, 0, 0.5);
  display: flex;
  align-items: center;
  justify-content: center;
}

.modal {
  background-color: white;
  padding: 24px;
  border-radius: 8px;
  width: 90%;
  max-width: 480px;
  box-shadow: 0 10px 30px rgba(0, 0, 0, 0.2);
}

.modal h2 {
  margin-bottom: 20px;
  color: #333;
}

.form-group {
  margin-bottom: 16px;
}

.form-group label {
  display: block;
  margin-bottom: 8px;
  color: #666;
  font-weight: 500;
}

.form-group input {
  width: 100%;
  padding: 10px;
  border: 1px solid #ddd;
  border-radius: 4px;
  font-size: 14px;
}

.form-group input:focus {
  outline: none;
  border-color: #409eff;
}

.form-actions {
  display: flex;
  justify-content: flex-end;
  margin-top: 24px;
}
</style>