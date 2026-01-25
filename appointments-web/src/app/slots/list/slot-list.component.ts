import { Component, OnInit } from '@angular/core';
import { Slot } from '../slot';
import { SlotService } from '../slot.service';
import { Router } from '@angular/router';
import { RouterModule } from '@angular/router';
import { CommonModule, NgFor } from '@angular/common';

@Component({
  standalone: true,
  selector: 'slot-list',
  imports: [CommonModule, NgFor, RouterModule],
  templateUrl: 'slot-list.component.html',
  styleUrls: ['slot-list.component.scss']
})
export class SlotListComponent implements OnInit {

  public slots: Slot[] = [];

  constructor(private slotService: SlotService, private router: Router) {
  }

  selectSlot(slot: Slot) {
      console.log('Clicked slot:', slot);
      this.router.navigate(['appointments/new'], {
          queryParams: { slotId: slot.id}
          });
      }

  public ngOnInit(): void {
    this.slotService.getSlots().subscribe(response => this.slots = response);
  }

}
