<script setup lang="ts">
import { ref, onMounted } from "vue";
import { getIntervals, addInterval } from "../api/intervals";
import type { Interval } from "../types/interval";

const intervals = ref<Interval[]>([]);

const form = ref<Interval>({
  start: 0,
  end: 0,
  type: "WORK",
});

const error = ref<string | null>(null);

const load = async () => {
  const res = await getIntervals();
  intervals.value = res.data;
};

const submit = async () => {
  error.value = null;

  try {
    await addInterval(form.value);

    await load();

    form.value.start = 0;
    form.value.end = 0;
    form.value.type = "WORK";
  } catch (e: any) {
    error.value = e.response?.data || "Ошибка добавления интервала";
  }
};

onMounted(load);
</script>

<template>
  <div class="container">
    <h2>Activity intervals</h2>

    <div>
      <input v-model.number="form.start" type="number" placeholder="Start (0-86400)" />
      <input v-model.number="form.end" type="number" placeholder="End (0-86400)" />

      <select v-model="form.type">
        <option value="WORK">WORK</option>
        <option value="BREAK">BREAK</option>
      </select>

      <button @click="submit">Добавить</button>
    </div>

    <p v-if="error" style="color: red">
      {{ error }}
    </p>

    <table border="1" cellpadding="6">
      <thead>
        <tr>
          <th>Start</th>
          <th>End</th>
          <th>Type</th>
        </tr>
      </thead>

      <tbody>
        <tr v-for="i in intervals" :key="i.id">
          <td>{{ i.start }}</td>
          <td>{{ i.end }}</td>
          <td>{{ i.type }}</td>
        </tr>
      </tbody>
    </table>
  </div>
</template>

<style scoped>
  .container {
    display: flex;
    flex-direction: column;
    gap: 16px;
  }

  input, select {
    padding: 8px 10px;
    border: 1px solid #d1d5db;
    border-radius: 6px;
    outline: none;
    transition: 0.2s;
  }

  input:focus, select:focus {
    border-color: #143e23;
    box-shadow: 0 0 0 2px rgba(34, 197, 94, 0.2);
  }

  button {
    padding: 8px 14px;
    border: none;
    border-radius: 6px;
    background: #22c55e;
    color: white;
    cursor: pointer;
    transition: 0.2s;
  }

  button:hover {
    background: #16a34a;
  }

  table {
    width: 100%;
    border-collapse: collapse;
    margin-top: 10px;
  }

  th {
    text-align: left;
    color: #104424;
    border-bottom: 2px solid #bbf7d0;
    padding: 8px;
  }

  td {
    padding: 8px;
    border-bottom: 1px solid #e5e7eb;
  }

  .error {
    color: #dc2626;
    font-size: 14px;
  }
</style>