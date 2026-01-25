import { Routes, RouterModule } from '@angular/router';
import { SlotListComponent } from './slots/list/slot-list.component';
import { AppointmentDetailsComponent } from './appointment-details/appointment-details.component';
import { AppointmentComponent } from './appointments/list/appointment.component';

export const routes: Routes = [
  { path: '', component: SlotListComponent },
  { path: 'appointments/new', component: AppointmentDetailsComponent },
  { path: 'appointments/:id', component: AppointmentDetailsComponent },
  { path: 'appointments', component: AppointmentComponent },
  { path: '**', redirectTo: '' }
];

export const AppRouting = RouterModule.forRoot(routes);