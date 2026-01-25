import { Component, OnInit } from '@angular/core';
import { Slot } from '../slots/slot';
import { ActivatedRoute, Router } from '@angular/router';
import { SlotService } from '../slots/slot.service';
import { AppointmentService } from '../appointments/appointment.service';
import { FormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';
import { NgFor } from '@angular/common';
import { PractitionerService } from '../Practitioners/practitioner.service'
import { PatientService } from '../Patients/patient.service'
import { Practitioner } from '../Practitioners/practitioner'
import { Patient } from '../Patients/patient'

@Component({
  standalone: true,
  selector: 'appointment-details',
  imports: [CommonModule, NgFor, FormsModule],
  templateUrl: './appointment-details.component.html',
})
export class AppointmentDetailsComponent implements OnInit {

  slot!: Slot;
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

  ngOnInit() {
    const slotId = this.route.snapshot.queryParamMap.get('slotId');

    if (slotId) {
      this.slotService.getSlot(+slotId).subscribe(slot => {
        this.slot = slot;
      });
    }

    // ✅ MOVE THESE INSIDE ngOnInit
    this.patientService.getPatients()
      .subscribe((p: Patient[]) => this.patients = p);

    this.practitionerService.getPractitioners()
      .subscribe((p: Practitioner[]) => this.practitioners = p);
  }

  book() {
    this.appointment.slotId = this.slot.id;

    this.appointmentService.book(this.appointment).subscribe({
      next: () => this.router.navigate(['/appointments']),
      error: (err: any) => alert(err.error.message)
    });
  }
}
