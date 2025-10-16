package se331.lab.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import se331.lab.DTO.EventParticipantDTO;

import java.util.List;
//10
@Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public class EventDTO {
        Long id;
        String category;
        String title;
        String description;
        String location;
        String date;
        String time;
        Boolean petAllowed;
        EventOrganizerDTO organizer;
        List<EventParticipantDTO> participants;
    }

