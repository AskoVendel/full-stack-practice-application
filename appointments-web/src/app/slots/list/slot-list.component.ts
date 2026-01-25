import { Component, OnInit } from '@angular/core';
import { Slot } from '../slot';
import { SlotService } from '../slot.service';
import { Router } from '@angular/router';
import { RouterModule } from '@angular/router';
import { CommonModule, NgFor } from '@angular/common';
import { FormsModule } from '@angular/forms';

@Component({
  standalone: true,
  selector: 'slot-list',
  imports: [CommonModule, NgFor, RouterModule, FormsModule],
  templateUrl: 'slot-list.component.html',
  styleUrls: ['slot-list.component.scss']
})
export class SlotListComponent implements OnInit {

  public slots: Slot[] = [];

  filters: {
      status?: string;
      service?: string;
    } = {};

  constructor(private slotService: SlotService, private router: Router) {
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

  public ngOnInit(): void {
    this.load();
  }

}
