public class Employee_Password_Auth {
    private String realPass="Pooshik@2005";

    public boolean auth(String pass){
        return pass.equals(realPass);
    }
}
