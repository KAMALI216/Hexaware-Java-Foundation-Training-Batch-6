package support.model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Objects;

public class Ticket {
    private final int ticketNumber;
    private final String user;
    private final String summary;
    private final String category;
    private final int priority;
    private final LocalDateTime createdAt;
    private  TicketStatus status;

    public Ticket(int ticketNumber,String user,
                  String summary,String category, int priority,
                  LocalDateTime createdAt,TicketStatus status)
    {
        this.category=category;
        this.ticketNumber=ticketNumber;
        this.createdAt=createdAt;
        this.status=status;
        this.summary=summary;
        this.user=user;
        this.priority = priority;
    }

    public String getCategory() {
        return category;
    }

    public int getPriority() {
        return priority;
    }

    public int getTicketNumber() {
        return ticketNumber;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public String getSummary() {
        return summary;
    }

    public String getUser() {
        return user;
    }

    public TicketStatus getStatus() {
        return status;
    }

    public void setStatus(TicketStatus status) {
        this.status = status;
    }

    @Override
    public boolean equals(Object obj)
    {
        if(this==obj)
        {
            return true;
        }
        else if(!(obj instanceof Ticket))
        {
            return false;
        }
        Ticket other=(Ticket)obj;
        return this.user.equals(other.user)
                && this.summary.equals(other.summary);
    }
    @Override
    public int hashCode()
    {
        return Objects.hash(user,summary);
    }
    @Override
    public String toString() {
        return ticketNumber + " | " + user + " | "
                + summary + " | " + category + " | "
                + priority + " | " + createdAt + " | "
                + status;
    }
}
