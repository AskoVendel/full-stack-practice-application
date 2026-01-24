package com.kodality.appointments.slot;

import java.time.OffsetDateTime;

import io.micronaut.core.annotation.Introspected;
import lombok.Data;

@Introspected
@Data
public class SlotParams {
  private String status;
  private String service;
  private OffsetDateTime time;
}
