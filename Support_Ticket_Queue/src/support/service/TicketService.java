package support.service;

import support.model.Ticket;
import support.model.TicketStatus;

import java.util.*;

public class TicketService {
    public List<Ticket> removeDuplicates(List<Ticket> tickets) {

        List<Ticket> temp = new ArrayList<>(tickets);

        temp.sort(Comparator.comparing(Ticket::getCreatedAt));

        Set<Ticket> set = new LinkedHashSet<>();

        for (Ticket t : temp) {
            set.add(t);
        }

        List<Ticket> res = new ArrayList<>(set);

        return res;
    }
    public List<Ticket> sortTickets(List<Ticket> list)
    {
        List<Ticket> temp = new ArrayList<>(list);
        temp.sort(Comparator.comparingInt(Ticket::getPriority).reversed()
                .thenComparing(Ticket::getCreatedAt)
                .thenComparingInt(Ticket::getTicketNumber));
        return temp;
    }
    public void processTickets(List<Ticket> tickets) {
        PriorityQueue<Ticket> queue = new PriorityQueue<>(Comparator.comparing(Ticket::getPriority).reversed()
                .thenComparing(Ticket::getCreatedAt)
                .thenComparing(Ticket::getTicketNumber));
        queue.addAll(tickets);
        while (!queue.isEmpty()) {
            Ticket t = queue.poll();
            System.out.println(t);
        }
    }
        public Map<String, Integer> countByCategory(List<Ticket> list) {

            HashMap<String, Integer> map = new HashMap<>();

            for (Ticket t : list) {

                String cat = t.getCategory();

                map.put(cat, map.getOrDefault(cat, 0) + 1);
            }

            return map;
        }


public Map<String, Integer> countByUser(List<Ticket> tickets) {
    Map<String, Integer> map=new TreeMap<>();
    for(Ticket t:tickets)
    {
        String name=t.getUser();
        map.put(name, map.getOrDefault(name,0)+1);


    }
    return map;
}
public void removeResolvedTickets(List<Ticket> tickets) {
    Iterator<Ticket> it=tickets.iterator();
    while(it.hasNext())
    {
        if(it.next().getStatus()== TicketStatus.RESOLVED)
        {
            it.remove();
        }
    }


}
}
