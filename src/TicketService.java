import java.util.ArrayList;
import java.util.List ;
import java.util.Optional ;

public class TicketService {

    private List<Ticket> tickets = new ArrayList<>() ;
    private Long ticketCounter = 1L ;

    public Ticket createTicket(String title, String description, User user) {
        Ticket ticket = new Ticket(ticketCounter++, title, description, user) ;
        tickets.add(ticket);
        return ticket;
    }

    public Optional<Ticket> findTicketById(Long id) {
        return tickets.stream()
                .filter(t -> t.getId().equals(id))
                .findFirst() ;
    }

    public List<Ticket> getAllTickets() {
        return tickets ;
    }
}