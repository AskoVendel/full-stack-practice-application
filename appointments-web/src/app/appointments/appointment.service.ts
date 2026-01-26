import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Appointment } from './appointment';

@Injectable({ providedIn: 'root' })
export class AppointmentService {

  constructor(private readonly http: HttpClient) {}

  public book(appointment: Appointment): Observable<Appointment> {
      return this.http.post<Appointment>(
        '/api/appointments/book',
        appointment
      );
    }

    public cancel(id: number): Observable<void> {
      return this.http.delete<void>(`/api/appointments/${id}`);
    }

    public update(appointment: Appointment): Observable<Appointment> {
      return this.http.put<Appointment>(
        `/api/appointments/${appointment.id}`,
        appointment
      );
    }

    public getAppointment(id: number): Observable<Appointment> {
      return this.http.get<Appointment>(`/api/appointments/${id}`);
    }

    public getAppointments(filters?: any): Observable<Appointment[]> {
      return this.http.get<Appointment[]>('/api/appointments/views', { params: filters });
    }
}
