import java.util.*;
public class Booking_App {
    static void BusApproval(String name,ArrayList<Bus> list){
        int found =0;
        for( Bus ptr:list){
            if(ptr.getBus_Name().equalsIgnoreCase(name)) {
                if(ptr.getVerified()){
                    System.out.println("The Bus is Already Verified.....");
                    found=1;
                    break;
                }
                ptr.setVerified(true);
                System.out.println("Succesfully Verified.......");
                found=1;
                break;
            }
        }
        if(found==0){
            System.out.println("No Such Bus Name RE-Enter it");
        }
    }
    public static void viewTicket(ArrayList<Ticket>tickets,String vipn){
        int foundTicket=0;
        for(Ticket ptr:tickets){
            if (ptr.getPassengerName().equals(vipn)) {
                ptr.showTicket();
                foundTicket=1;
            }
        }
        if(foundTicket==0){
            System.out.println("No Tickets Found In Our Server...");
        }
    }
    public static void main(String args[]){
        Scanner s=new Scanner(System.in);
        Employee_Password_Auth checkApi=new Employee_Password_Auth();
        ArrayList<Ticket>tickets=new ArrayList<Ticket>();
        ArrayList<Bus>buses=new ArrayList<Bus>();
        boolean app_Start=true;
        while(app_Start) {
            System.out.println("If You Are An Employee Press 1");
            System.out.println("If You Are an Customer Press 2");
            System.out.println("If You Are an Bus Owner Trying To add new Bus Press 3");
            System.out.println("Press 0 to Exit the app....");
            int user = s.nextInt();
            if (user == 1) {
                System.out.println("Welcome Dear Employee Enter Your Password Below to Loging in");
                System.out.print("Enter Your Password: ");
                s.nextLine();
                String pass = s.nextLine();
                if(checkApi.auth(pass)){
                    System.out.println("Welcome employee........");
                    System.out.println("Here are the list of unverified Buses..");
                    for(Bus ptr1:buses){
                        if(!ptr1.getVerified()){
                            System.out.println(ptr1.getBus_Name());
                        }
                    }
                    System.out.print("Enter The Bus Name To Be Verified: ");
                    String vb=s.nextLine();
                    BusApproval(vb,buses);
                }
                else{
                    System.out.println("It Seems Like You Entered Wrong Password");
                }
            }
            else if (user == 2) {
                System.out.println("Welcome Dear User........");
                System.out.println("Press 4 for Booking");
                System.out.println("Press 5 for Cancelling");
                System.out.println("Press 6 to View Your Ticket");
                s.nextLine();
                int choice=s.nextInt();
                if(choice==4){
                    System.out.println("Dear User Welcome To Our Booking Portal.....");
                    System.out.println("Below Are The Available Buses In Our Application");
                    for(Bus ptr2:buses){
                        if(ptr2.getVerified()){
                            System.out.println("Bus Name: "+ptr2.getBus_Name()+" Travel Route: "+ptr2.getRoute());
                        }
                    }
                    int operation=0;
                    System.out.print("Dear User Kindly Enter Passenger Name: ");
                    s.nextLine();
                    String pn=s.nextLine();
                    System.out.println("Enter The Name Of The Bus You Need to Travel: ");
                    String bn=s.nextLine();
                    System.out.println("Enter The Number of Seats Requires: ");
                    int st=s.nextInt();
                    for(Bus ptr3:buses){
                        if(ptr3.getBus_Name().equalsIgnoreCase(bn) && ptr3.getVerified()){
                            if(ptr3.getCapacity()>=st){
                                operation=1;
                                ptr3.setCapacity(ptr3.getCapacity()-st);
                                break;
                            }
                            else {
                                operation=2;
                                break;
                            }
                        }
                    }
                    if(operation==1){
                        System.out.println("Your Booking Was Sucessfull....");
                        tickets.add(new Ticket(pn,bn,st));
                        System.out.print("TO VIEW YOUR TICKET KINDLY ENTER YOUR PASSENGER NAME: ");
                        s.nextLine();
                        String vpn=s.nextLine();
                        viewTicket(tickets,vpn);
                    }
                    else if(operation==0){
                        System.out.println("No Bus Found In That Name");
                    }
                    else {
                        System.out.println("There is No seats available sorry...");
                    }

                }
                else if (choice==5) {
                    System.out.println("If You Forgot Your Ticket ID Use View Ticket Option");
                    System.out.print("Kindly Enter Your TicketId: ");
                    int tic=s.nextInt();
                    boolean ticketFound=false;
                    for(Ticket t:tickets){
                        if(t.getTicketId()==tic){
                            ticketFound=true;

                            for(Bus b:buses){
                                if(t.getBusName().equalsIgnoreCase(b.getBus_Name())){
                                    b.setCapacity(b.getCapacity()+t.getSeatsBooked());
                                    break;
                                }
                            }

                            tickets.remove(t);
                            System.out.println("Your Cancellation is Sucessfull....");
                            break;
                        }
                    }
                    if(!ticketFound){
                        System.out.println("There Is No Such Ticket ID Kindly Verify And Try Again....");
                    }
                } else if (choice==6) {
                    System.out.print("Enter The Passenger Name: ");
                    s.nextLine();
                    String vname=s.nextLine();
                    viewTicket(tickets,vname);
                } else{
                    System.out.println("Enter a Valid Input");
                }
            }
            else if (user == 3) {
                System.out.println("welcome Patners ......");
                System.out.print("Enter Bus Name: ");
                s.nextLine();
                String Bus=s.nextLine();
                System.out.print("Enter Bus Capacity: ");
                int capa=s.nextInt();
                System.out.print("Is Your Bus AC(true/false): ");
                boolean choice=s.nextBoolean();
                System.out.print("Enter The Travel Route: ");
                s.nextLine();
                String rt=s.nextLine();
                buses.add(new Bus(Bus,choice,capa,rt));
                System.out.println();
                System.out.println("You Sucessfully registered Our Team Will Verify Your Bus in 2 Working Days....!");
            } else if (user==0) {
                System.out.println("Thank You For Using Our Service.....!!!!");
                return;
            } else {
                System.out.println("You Entered Invalid input");
                continue;
            }

        }
    }
}
