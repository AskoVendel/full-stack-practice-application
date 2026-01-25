import { Component, OnInit } from '@angular/core';
import { AppointmentService } from '../appointment.service';
import { CommonModule, NgFor } from '@angular/common';
import { RouterModule } from '@angular/router';
import { Appointment } from '../appointment';

@Component({
  standalone: true,
  selector: 'appointment',
  imports: [CommonModule, NgFor, RouterModule],
  templateUrl: 'appointment.component.html',
  styleUrl: 'appointment.component.scss'
})
export class AppointmentComponent implements OnInit {

    public appointments: Appointment[] = [];

  constructor(private appointmentService: AppointmentService) {
  }

  public ngOnInit(): void {
    this.appointmentService.getAppointments().subscribe(response => this.appointments = response);
  }

}
