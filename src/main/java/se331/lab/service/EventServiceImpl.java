package se331.lab.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import se331.lab.dao.EventDao;
import se331.lab.dao.OrganizerDao;
import se331.lab.entity.Event;
import se331.lab.entity.Organizer;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EventServiceImpl implements EventService {
    final EventDao eventDao;
    final OrganizerDao organizerDao;

    @Override
    public Integer getEventSize() {
        return eventDao.getEventSize();
    }

    @Override
    public Page<Event> getEvents(Integer pageSize, Integer page) {
        return eventDao.getEvents(pageSize, page);
    }

    @Override
    public Event getEvent(Long id) {
        return eventDao.getEvent(id);
    }

    @Override
    @Transactional
    public Event save(Event event) {
        // 1. ดึง Organizer จาก database
        Organizer organizer = organizerDao.findById(event.getOrganizer().getId())
                .orElseThrow(() -> new RuntimeException("Organizer not found with id: " + event.getOrganizer().getId()));

        // 2. กำหนด Organizer ให้กับ Event
        event.setOrganizer(organizer);

        // 3. ⭐ เพิ่ม Event เข้าไปใน ownEvents ของ Organizer
        organizer.getOwnEvents().add(event);

        // 4. บันทึก Event (JPA จะจัดการ relationship ให้อัตโนมัติ)
        return eventDao.save(event);
    }
}