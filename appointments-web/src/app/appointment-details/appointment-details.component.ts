import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';

import { Slot } from '../slots/slot';
import { SlotService } from '../slots/slot.service';
import { AppointmentService } from '../appointments/appointment.service';
import { PatientService } from '../Patients/patient.service';
import { PractitionerService } from '../Practitioners/practitioner.service';
import { Patient } from '../Patients/patient';
import { Practitioner } from '../Practitioners/practitioner';

@Component({
  standalone: true,
  selector: 'appointment-details',
  imports: [CommonModule, FormsModule],
  templateUrl: './appointment-details.component.html',
  styleUrl: 'appointment-details.component.scss'
})
export class AppointmentDetailsComponent implements OnInit {

  slot?: Slot;
  appointment: any = {};

  patients: Patient[] = [];
  practitioners: Practitioner[] = [];

  constructor(
    private route: ActivatedRoute,
    private slotService: SlotService,
    private appointmentService: AppointmentService,
    private patientService: PatientService,
    private practitionerService: PractitionerService,
    private router: Router
  ) {}

  ngOnInit(): void {

    const slotId = this.route.snapshot.queryParamMap.get('slotId');
    const appointmentId = this.route.snapshot.paramMap.get('id');


    if (slotId) {
      this.slotService.getSlots().subscribe(slots => {
        this.slot = slots.find(s => s.id === +slotId);
      });
    }

    if (appointmentId && appointmentId !== 'new') {
      this.appointmentService.getAppointment(+appointmentId)
        .subscribe(a => {
          this.appointment = a;

          if (!this.slot && this.appointment.slotId) {
            this.slotService.getSlots({ id: this.appointment.slotId }).subscribe(slots => {
              this.slot = slots[0];
            });
          }
        });
    }

    this.patientService.getPatients().subscribe(p => this.patients = p);
    this.practitionerService.getPractitioners().subscribe(p => this.practitioners = p);
  }

  goToAppointments(): void {
    this.router.navigate(['/appointments']);
  }

  book(): void {
    if (!this.slot) {
      alert('Slot not loaded');
      return;
    }

    this.appointment.slotId = this.slot.id;

    this.appointmentService.book(this.appointment).subscribe({
      next: () => this.router.navigate(['/appointments']),
      error: err => alert(err.error?.message ?? 'Booking failed')
    });
  }

  cancel(): void {
    if (!this.appointment?.id) {
      alert('No appointment to cancel');
      return;
    }

    if (!confirm('Are you sure you want to cancel this appointment?')) {
      return;
    }

    this.appointmentService.cancel(this.appointment.id).subscribe({
      next: () => {
        alert('Appointment canceled');
        this.router.navigate(['/appointments']);
      },
      error: err => {
        alert(err.error?.message ?? 'Failed to cancel appointment');
      }
    });
  }

  update(): void {
    if (!this.appointment?.id) {
      alert('No appointment loaded to update');
      return;
    }

    this.appointmentService.update(this.appointment).subscribe({
      next: () => alert('Appointment updated successfully!'),
      error: err => alert(err.error?.message ?? 'Update failed')
    });
    this.router.navigate(['/appointments']);
  }

  getPatientName(): string {
    if (!this.appointment?.patientId) return '';
    const p = this.patients.find(pt => pt.id === this.appointment.patientId);
    return p ? `${p.firstName} ${p.lastName}` : '';
  }

  getPractitionerName(): string {
    if (!this.appointment?.practitionerId) return '';
    const d = this.practitioners.find(dr => dr.id === this.appointment.practitionerId);
    return d ? d.name : '';
  }

}
