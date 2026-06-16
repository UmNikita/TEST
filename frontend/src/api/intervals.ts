import axios from "axios";
import type { Interval } from "../types/interval";

const api = axios.create({
  baseURL: "http://localhost:8080/api",
});

export const getIntervals = () => {
  return api.get<Interval[]>("/intervals");
};

export const addInterval = (data: Interval) => {
  return api.post<Interval>("/intervals", data);
};