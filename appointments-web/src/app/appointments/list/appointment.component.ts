import { Component, OnInit } from '@angular/core';
import { AppointmentService } from '../appointment.service';
import { CommonModule, NgFor } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Appointment } from '../appointment';
import { PatientService } from '../../Patients/patient.service';
import { PractitionerService } from '../../Practitioners/practitioner.service';
import { SlotService } from '../../slots/slot.service';
import { ServiceCategory } from '../../ServiceCategory/service-category';
import { ServiceCategoryService } from '../../ServiceCategory/service-category.service';
import { Router } from '@angular/router';
import { RouterModule } from '@angular/router';

@Component({
  standalone: true,
  selector: 'appointment',
  imports: [CommonModule, NgFor, FormsModule, RouterModule],
  templateUrl: 'appointment.component.html',
  styleUrl: 'appointment.component.scss'
})
export class AppointmentComponent implements OnInit {

  public appointments: Appointment[] = [];

  constructor(
    private appointmentService: AppointmentService,
    private patientService: PatientService,
    private practitionerService: PractitionerService,
    private slotService: SlotService,
    private serviceCategoryService: ServiceCategoryService,
    private router: Router
  ) {}

  public filters: {
    patientId?: number;
    practitionerId?: number;
    status?: string;
    service?: string;
  } = {};

  public patients: any[] = [];
  public practitioners: any[] = [];
  public serviceOptions: ServiceCategory[] = [];
  public serviceMap: Record<string, string> = {};

  load() {
    const params: any = { ...this.filters };

    if (!params.patientId) delete params.patientId;
    if (!params.practitionerId) delete params.practitionerId;
    if (!params.status) delete params.status;
    if (!params.service) delete params.service;

    this.appointmentService
      .getAppointments(params)
      .subscribe(a => this.appointments = a);
  }

  getServiceName(code: string): string {
      return this.serviceMap[code] ?? code;
    }

  selectAppointment(appointment: Appointment) {
    console.log('Clicked appointment:', appointment);
    this.router.navigate(['appointments', appointment.id]);
  }

  goToSlots(): void {
    this.router.navigate(['/slots']);
  }

  ngOnInit(): void {

    this.patientService.getPatients().subscribe(p => this.patients = p);
    this.practitionerService.getPractitioners().subscribe(p => this.practitioners = p);
    this.serviceCategoryService.getServices().subscribe(services => {
      this.serviceOptions = services;
      this.serviceMap = Object.fromEntries(services.map(s => [s.code, s.name]));
    });
    this.load();
  }

}
