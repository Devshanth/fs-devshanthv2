package lk.campusconnect.traditional.web;
import lk.campusconnect.traditional.repository.*; import lk.campusconnect.traditional.domain.*; import org.springframework.stereotype.Controller; import org.springframework.ui.Model; import org.springframework.web.bind.annotation.*; import java.time.LocalDateTime;
@Controller public class WebController {
private final EventRepository events; private final ClubRepository clubs; private final VenueRepository venues; private final RegistrationRepository registrations;
public WebController(EventRepository e,ClubRepository c,VenueRepository v,RegistrationRepository r){events=e;clubs=c;venues=v;registrations=r;}
@GetMapping("/") public String home(Model m){m.addAttribute("events",events.findAll());m.addAttribute("clubs",clubs.findAll());return "index";}
@GetMapping("/login") public String login(){return "login";}
@GetMapping("/events/new") public String form(Model m){m.addAttribute("clubs",clubs.findAll());m.addAttribute("venues",venues.findAll());return "event-form";}
@PostMapping("/events") public String create(@RequestParam String title,@RequestParam String description,@RequestParam Long clubId,@RequestParam Long venueId,@RequestParam String startsAt,@RequestParam String endsAt,@RequestParam Integer capacity){Event e=new Event();e.setTitle(title);e.setDescription(description);e.setClub(clubs.findById(clubId).orElseThrow());e.setVenue(venues.findById(venueId).orElseThrow());e.setStartsAt(LocalDateTime.parse(startsAt));e.setEndsAt(LocalDateTime.parse(endsAt));e.setCapacity(capacity);events.save(e);return "redirect:/";}
@PostMapping("/events/{id}/register") public String register(@PathVariable Long id,@RequestParam String studentName,@RequestParam String studentEmail){Registration r=new Registration();r.setEvent(events.findById(id).orElseThrow());r.setStudentName(studentName);r.setStudentEmail(studentEmail);registrations.save(r);return "redirect:/?registered";}
}