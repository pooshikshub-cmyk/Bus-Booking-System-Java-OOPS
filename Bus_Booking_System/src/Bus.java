public class Bus {
    private String Bus_Name;
    private boolean AC;
    private int capacity;
    private String route;
    private boolean isVerified;

    public Bus(String name,boolean ac,int cap,String rut){
        this.Bus_Name=name;
        this.AC=ac;
        this.capacity=cap;
        this.route=rut;
        this.isVerified=false;
    }

    public void setVerified(boolean approval){
        this.isVerified=approval;
    }

    public String getBus_Name(){
        return Bus_Name;
    }

    public boolean getVerified(){
        return isVerified;
    }
    public int getCapacity(){
        return capacity;
    }

    public String getRoute(){
        return route;
    }

    public void setCapacity(int newCap){
        this.capacity= newCap;
    }

    public void show(){
        System.out.println("Bus Name : "+Bus_Name+" AC...? : "+(AC?"YES ":"NO ")+"Total available seats "+capacity+" Route: "+route);
    }
}
