<script setup lang="ts">
import { onMounted, ref } from 'vue'

interface Student {
  id?: number
  name: string
  email: string
  course: string
}

const API = '/api/students'
const students = ref<Student[]>([])
const form = ref<Student>({ name: '', email: '', course: '' })
const error = ref('')

async function request(url: string, options?: RequestInit) {
  error.value = ''
  const response = await fetch(url, options)
  if (!response.ok) throw new Error(`Request failed (${response.status})`)
  return response
}

async function load() {
  try {
    students.value = await (await request(API)).json()
  } catch (e) {
    error.value = (e as Error).message
  }
}

// Creates a new student, or updates one if the form has an id
async function save() {
  const { id } = form.value
  try {
    await request(id ? `${API}/${id}` : API, {
      method: id ? 'PUT' : 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify(form.value),
    })
    reset()
    await load()
  } catch (e) {
    error.value = (e as Error).message
  }
}

function edit(student: Student) {
  form.value = { ...student }
}

function reset() {
  form.value = { name: '', email: '', course: '' }
}

async function remove(student: Student) {
  if (!confirm(`Delete ${student.name}?`)) return
  try {
    await request(`${API}/${student.id}`, { method: 'DELETE' })
    if (form.value.id === student.id) reset()
    await load()
  } catch (e) {
    error.value = (e as Error).message
  }
}

onMounted(load)
</script>

<template>
  <main>
    <h1>Students</h1>

    <form @submit.prevent="save">
      <input v-model="form.name" placeholder="Name" required />
      <input v-model="form.email" type="email" placeholder="Email" required />
      <input v-model="form.course" placeholder="Course" required />
      <button type="submit">{{ form.id ? 'Update' : 'Add' }}</button>
      <button v-if="form.id" type="button" @click="reset">Cancel</button>
    </form>

    <p v-if="error" class="error">{{ error }}</p>

    <table>
      <thead>
        <tr>
          <th>Name</th>
          <th>Email</th>
          <th>Course</th>
          <th>Actions</th>
        </tr>
      </thead>
      <tbody>
        <tr v-for="student in students" :key="student.id">
          <td>{{ student.name }}</td>
          <td>{{ student.email }}</td>
          <td>{{ student.course }}</td>
          <td>
            <button @click="edit(student)">Edit</button>
            <button @click="remove(student)">Delete</button>
          </td>
        </tr>
        <tr v-if="students.length === 0">
          <td colspan="4">No students yet.</td>
        </tr>
      </tbody>
    </table>
  </main>
</template>

<style scoped>
main {
  max-width: 800px;
  margin: 2rem auto;
  padding: 0 1rem;
  font-family: sans-serif;
}

form {
  display: flex;
  flex-wrap: wrap;
  gap: 0.5rem;
  margin-bottom: 1rem;
}

input,
button {
  padding: 0.5rem;
}

td button {
  margin-right: 0.5rem;
}

table {
  width: 100%;
  border-collapse: collapse;
}

th,
td {
  border: 1px solid #ccc;
  padding: 0.5rem;
  text-align: left;
}

.error {
  color: #c00;
}
</style>
