package se331.lab.config;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.ApplicationListener;
import org.springframework.stereotype.Component;
import se331.lab.entity.Event;
import se331.lab.entity.Organizer;
import se331.lab.entity.Participant;
import se331.lab.repository.EventRepository;
import se331.lab.repository.OrganizerRepository;
import se331.lab.repository.ParticipantRepository;

import java.util.List;

@Component
@RequiredArgsConstructor
public class InitApp implements ApplicationListener<ApplicationReadyEvent> {

    final EventRepository eventRepository;
    final OrganizerRepository organizerRepository;
    final ParticipantRepository participantRepository;

    @Override
    @Transactional
    public void onApplicationEvent(ApplicationReadyEvent event) {

        // สร้าง Organizers
        Organizer org1 = organizerRepository.save(Organizer.builder()
                .name("Tech Events Co.")
                .build());

        Organizer org2 = organizerRepository.save(Organizer.builder()
                .name("Community Builders")
                .build());

        // สร้าง Participants 5 คน
        Participant p1 = participantRepository.save(Participant.builder()
                .name("John Doe")
                .telNo("081-111-1111")
                .build());

        Participant p2 = participantRepository.save(Participant.builder()
                .name("Jane Smith")
                .telNo("081-222-2222")
                .build());

        Participant p3 = participantRepository.save(Participant.builder()
                .name("Bob Johnson")
                .telNo("081-333-3333")
                .build());

        Participant p4 = participantRepository.save(Participant.builder()
                .name("Alice Brown")
                .telNo("081-444-4444")
                .build());

        Participant p5 = participantRepository.save(Participant.builder()
                .name("Charlie Wilson")
                .telNo("081-555-5555")
                .build());

        // สร้าง Events
        Event event1 = eventRepository.save(Event.builder()
                .title("Tech Conference 2025")
                .category("technology")
                .description("Annual tech conference")
                .location("Bangkok Convention Center")
                .date("2025-11-15")
                .time("09:00")
                .petAllowed(false)
                .organizer(org1)
                .participants(List.of(p1, p2, p3))  // 3 คนแรก
                .build());

        Event event2 = eventRepository.save(Event.builder()
                .title("Community Meetup")
                .category("community")
                .description("Monthly community gathering")
                .location("Central Park")
                .date("2025-11-20")
                .time("14:00")
                .petAllowed(true)
                .organizer(org2)
                .participants(List.of(p1, p2, p3, p4))  // 3 คนแรก + p4
                .build());

        Event event3 = eventRepository.save(Event.builder()
                .title("Workshop Day")
                .category("education")
                .description("Hands-on workshop")
                .location("Innovation Hub")
                .date("2025-11-25")
                .time("10:00")
                .petAllowed(false)
                .organizer(org1)
                .participants(List.of(p1, p2, p3, p5))  // 3 คนแรก + p5
                .build());

        Event event4 = eventRepository.save(Event.builder()
                .title("Networking Event")
                .category("business")
                .description("Professional networking")
                .location("Downtown Hotel")
                .date("2025-12-01")
                .time("18:00")
                .petAllowed(false)
                .organizer(org2)
                .participants(List.of(p4, p5, p1, p2))  // p4, p5 + 2 คนจาก 3 คนแรก
                .build());

        Event event5 = eventRepository.save(Event.builder()
                .title("Charity Run")
                .category("sports")
                .description("5K charity run")
                .location("City Stadium")
                .date("2025-12-10")
                .time("07:00")
                .petAllowed(true)
                .organizer(org1)
                .participants(List.of(p3, p4, p5))  // อีก 2 คน + 1 คนจาก 3 คนแรก
                .build());

        System.out.println("Data initialized successfully!");
    }
}