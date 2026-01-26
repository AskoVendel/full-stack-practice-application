import { Component, OnInit } from '@angular/core';
import { Slot } from '../slot';
import { SlotService } from '../slot.service';
import { Router } from '@angular/router';
import { RouterModule } from '@angular/router';
import { CommonModule, NgFor } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ServiceCategory } from '../../ServiceCategory/service-category';
import { ServiceCategoryService } from '../../ServiceCategory/service-category.service';

@Component({
  standalone: true,
  selector: 'slot-list',
  imports: [CommonModule, NgFor, RouterModule, FormsModule],
  templateUrl: 'slot-list.component.html',
  styleUrls: ['slot-list.component.scss']
})
export class SlotListComponent implements OnInit {

  public slots: Slot[] = [];
  public filters: { status?: string; service?: string } = {};

  public serviceMap: Record<string, string> = {};
  public serviceOptions: ServiceCategory[] = [];

  constructor(
      private slotService: SlotService,
      private router: Router,
      private serviceCategoryService: ServiceCategoryService) {
  }

  load() {
    const params: any = { ...this.filters };

    if (!params.status) delete params.status;
    if (!params.service) delete params.service;

    this.slotService
      .getSlots(params)
      .subscribe(slots => this.slots = slots);
  }

  selectSlot(slot: Slot) {
      console.log('Clicked slot:', slot);
      this.router.navigate(['appointments/new'], {
          queryParams: { slotId: slot.id}
          });
      }

  getServiceName(slot: Slot) {
      return this.serviceMap[slot.service] ?? slot.service;
    }

  goToAppointments(): void {
    this.router.navigate(['/appointments']);
  }

  public ngOnInit(): void {

    this.serviceCategoryService.getServices().subscribe(services => {
          this.serviceOptions = services;
          this.serviceMap = Object.fromEntries(
            services.map(s => [s.code, s.name])
          );
        });

    this.load();
  }

}
