package com.tl.spotcash.agencybanking.custommodels.cbsIntegrator;

import com.tl.spotcash.agencybanking.custommodels.event.Event;
import lombok.Data;

import java.util.List;

@Data
public class EventsCbsResponse {
    private List<Event> event;
}
