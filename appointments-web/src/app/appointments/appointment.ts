export interface Appointment {
    id: number;
    slotId: number;
    patientId: number;
    practitionerId: number;
    status: string;
    comment: string;
}
