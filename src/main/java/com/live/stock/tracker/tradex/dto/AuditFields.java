package com.live.stock.tracker.tradex.dto;

import java.time.Instant;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class AuditFields {

    private Instant createdOn;

    private String createdBy;

    private Instant updatedOn;

    private String updatedBy;
}
