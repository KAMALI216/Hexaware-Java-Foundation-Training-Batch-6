package support.app;

import support.model.Ticket;
import support.model.TicketStatus;
import support.service.TicketService;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class Main {

    public static void main(String[] args) {

        List<Ticket> ticketList = new ArrayList<>();

        LocalDateTime baseTime =
                LocalDateTime.of(2026, 12, 28, 9, 0);

        // Create 30 sample tickets

        ticketList.add(new Ticket(101, "Anita", "Login issue",
                "Software", 3, baseTime, TicketStatus.OPEN));

        ticketList.add(new Ticket(102, "Divya", "Network issue",
                "Network", 5, baseTime.plusMinutes(10), TicketStatus.OPEN));

        ticketList.add(new Ticket(103, "Anita", "Login issue",
                "Software", 3, baseTime.plusMinutes(20), TicketStatus.OPEN));

        ticketList.add(new Ticket(104, "Bharath", "Printer issue",
                "Hardware", 5, baseTime.plusMinutes(30), TicketStatus.OPEN));

        ticketList.add(new Ticket(105, "Venkat", "Password reset",
                "Software", 2, baseTime.plusMinutes(40), TicketStatus.RESOLVED));

        ticketList.add(new Ticket(106, "Karthik", "Mouse issue",
                "Hardware", 2, baseTime.plusMinutes(50), TicketStatus.OPEN));

        ticketList.add(new Ticket(107, "Meera", "VPN issue",
                "Network", 4, baseTime.plusMinutes(60), TicketStatus.OPEN));

        ticketList.add(new Ticket(108, "Divya", "Network issue",
                "Network", 5, baseTime.plusMinutes(70), TicketStatus.OPEN));

        ticketList.add(new Ticket(109, "Asha", "Email issue",
                "Software", 3, baseTime.plusMinutes(80), TicketStatus.IN_PROGRESS));

        ticketList.add(new Ticket(110, "Rahul", "Monitor issue",
                "Hardware", 4, baseTime.plusMinutes(90), TicketStatus.OPEN));






        // Create service object

        TicketService service = new TicketService();



        System.out.println("\n==========================================");
        System.out.println("          ORIGINAL TICKETS");
        System.out.println("==========================================");

        System.out.println("Total tickets: " + ticketList.size());

        for (Ticket t : ticketList) {
            System.out.println(t);
        }


        System.out.println("          DUPLICATE REMOVAL");


        List<Ticket> uniqueTickets =
                service.removeDuplicates(ticketList);

        System.out.println("Before removal: " + ticketList.size());

        System.out.println("After removal: " + uniqueTickets.size());

        System.out.println("Duplicates removed: "
                + (ticketList.size() - uniqueTickets.size()));

        System.out.println("\nUnique Tickets:");

        for (Ticket t : uniqueTickets) {
            System.out.println(t);
        }



        System.out.println("          SORTED TICKETS");


        List<Ticket> sortedTickets =
                service.sortTickets(uniqueTickets);

        for (Ticket t : sortedTickets) {
            System.out.println(t);
        }



        System.out.println("          PRIORITY QUEUE PROCESSING");


        service.processTickets(sortedTickets);



        System.out.println("          CATEGORY-WISE REPORT");


        Map<String, Integer> categoryReport =
                service.countByCategory(uniqueTickets);

        System.out.printf("%-20s %s%n", "Category", "Count");
        System.out.println("------------------------------------------");

        for (Map.Entry<String, Integer> entry :
                categoryReport.entrySet()) {

            System.out.printf("%-20s %d%n",
                    entry.getKey(),
                    entry.getValue());
        }



        System.out.println("          USER-WISE REPORT");


        Map<String, Integer> userReport =
                service.countByUser(uniqueTickets);

        System.out.printf("%-20s %s%n", "User", "Count");
        System.out.println("------------------------------------------");

        for (Map.Entry<String, Integer> entry :
                userReport.entrySet()) {

            System.out.printf("%-20s %d%n",
                    entry.getKey(),
                    entry.getValue());
        }





        System.out.println("          REMOVE RESOLVED TICKETS");


        int beforeRemoval = uniqueTickets.size();

        service.removeResolvedTickets(uniqueTickets);

        int afterRemoval = uniqueTickets.size();

        System.out.println("Before removal: " + beforeRemoval);

        System.out.println("After removal: " + afterRemoval);

        System.out.println("Resolved tickets removed: "
                + (beforeRemoval - afterRemoval));

        System.out.println("\nRemaining Tickets:");

        for (Ticket t : uniqueTickets) {
            System.out.println(t);
        }


        System.out.println("          FINAL PROJECT SUMMARY");


        System.out.printf("%-30s %d%n",
                "Original tickets:", ticketList.size());

        System.out.printf("%-30s %d%n",
                "Duplicate tickets removed:",
                ticketList.size() - beforeRemoval);

        System.out.printf("%-30s %d%n",
                "Unique tickets:", beforeRemoval);

        System.out.printf("%-30s %d%n",
                "Resolved tickets removed:",
                beforeRemoval - afterRemoval);

        System.out.printf("%-30s %d%n",
                "Remaining tickets:", afterRemoval);


    }
}