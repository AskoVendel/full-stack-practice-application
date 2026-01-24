package com.kodality.appointments.slot;

import jakarta.inject.Singleton;

import java.time.OffsetDateTime;
import java.util.List;
import lombok.RequiredArgsConstructor;

@Singleton
@RequiredArgsConstructor
public class SlotService {
  private final SlotRepository slotRepository;

  public Slot getSlot(Long id) {
    return slotRepository.load(id);
  }

  public List<Slot> getSlots(SlotParams params) {
    return slotRepository.getSlots(params);
  }

  public boolean isFree(Long slotId) {
    Slot slot = slotRepository.load(slotId);
    return SlotStatus.FREE.equals(slot.getStatus());
  }

  public boolean isExpired(Long slotId) {
    Slot slot = slotRepository.load(slotId);
    return OffsetDateTime.now().isAfter(slot.getEndTime());
  }

  public void updateStatus(Long slotId, String status) {
    slotRepository.updateStatus(slotId, status);
  }

}
