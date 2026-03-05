import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        TicketService ticketService = new TicketService();
        Scanner scanner = new Scanner(System.in);

        User admin = new User(1L, "Leslie", "ADMIN");
        User technician = new User(2L, "John", "TECHNICIAN");

        while (true) {
            System.out.println("\n=== HELP DESK SYSTEM ===");
            System.out.println("1. Create Ticket");
            System.out.println("2. View All Tickets");
            System.out.println("3. Assign Ticket");
            System.out.println("4. Add Comment");
            System.out.println("5. Change Status");
            System.out.println("6. Exit");

            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {

                case 1:
                    System.out.print("Title: ");
                    String title = scanner.nextLine();

                    System.out.print("Description: ");
                    String desc = scanner.nextLine();

                    Ticket ticket = ticketService.createTicket(title, desc, admin);
                    System.out.println("Ticket created with ID: " + ticket.getId());
                    break;

                case 2:
                    ticketService.getAllTickets()
                            .forEach(System.out::println);
                    break;

                case 3:
                    System.out.print("Enter Ticket ID: ");
                    Long assignId = Long.parseLong(scanner.nextLine());

                    ticketService.findTicketById(assignId)
                            .ifPresent(t -> {
                                t.assigned_to(technician);
                                System.out.println("Assigned to technician.");
                            });
                    break;

                case 4:
                    System.out.print("Enter Ticket ID: ");
                    Long commentId = Long.parseLong(scanner.nextLine());

                    ticketService.findTicketById(commentId)
                            .ifPresent(t -> {
                                System.out.print("Enter comment: ");
                                String message = scanner.nextLine();
                                t.addComment(new Comment(message, admin));
                                System.out.println("Comment added.");
                            });
                    break;

                case 5:
                    System.out.print("Enter Ticket ID: ");
                    Long statusId = Long.parseLong(scanner.nextLine());

                    ticketService.findTicketById(statusId)
                            .ifPresent(t -> {
                                t.changeStatus(TicketStatus.CLOSED);
                                System.out.println("Ticket closed.");
                            });
                    break;

                case 6:
                    System.out.println("Exiting system...");
                    return;

                default:
                    System.out.println("Invalid option.");
            }
        }
    }
}