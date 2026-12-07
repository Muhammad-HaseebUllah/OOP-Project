
package gf.project_q2;
public class bus extends vehicle {
    private double cap;
    

public bus(String id , String model , double base_rental_price , double cap) {
        super( id ,  model , base_rental_price);
        this.cap=cap;
}
public double getcap() {
    return cap;
}
public void setcap(double cap){
    this.cap=cap;
}
    @Override
   public double calc_price(int days) {
        return days * get_base_rental_price() * cap;
    }































}