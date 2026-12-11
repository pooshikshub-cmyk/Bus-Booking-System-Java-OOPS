import java.util.*;
public class Ticket {
    private static int idGenerator=100;
    private int TicketId;
    private String passengerName;
    private String BusName;
    private int SeatsBooked;

    public Ticket(String name,String Bname,int seat) {
        this.TicketId = ++idGenerator;
        this.passengerName = name;
        this.BusName = Bname;
        this.SeatsBooked = seat;
    }

    public int getTicketId(){
        return TicketId;
    }

    public String getBusName(){
        return BusName;
    }

    public int getSeatsBooked(){
        return SeatsBooked;
    }

    public String getPassengerName(){
        return passengerName;
    }
    public void showTicket(){
        System.out.println("Ticket ID: "+TicketId);
        System.out.println("Passenger Name: "+passengerName);
        System.out.println("Booked Bus: "+BusName);
        System.out.println("Total No Of Seats Booked: "+SeatsBooked);
    }
}
