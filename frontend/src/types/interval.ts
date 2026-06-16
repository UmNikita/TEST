export type ActivityType = "WORK" | "BREAK";

export interface Interval {
  id?: number;
  start: number;
  end: number;
  type: ActivityType;
}