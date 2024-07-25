package com.tl.spotcash.agencybanking.custommodels.event;

import lombok.Data;

import java.util.List;

@Data
public class GetEventsResponse {
    private String responseCode;
    private String errorMessage;
    private List<Event> events;
}
