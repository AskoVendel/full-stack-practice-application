export interface Appointment {
  id: number;
  status: string;
  service: string;
  startTime: string;
  endTime: string;
  patientName: string;
  practitionerName: string;
}
