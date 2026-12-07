
package gf.project_q2;


public class car extends vehicle{
    private  int num_of_seats;

     
    
public car(String id , String model , double base_rental_price , int num_of_seats){
       super( id ,  model , base_rental_price);
this.num_of_seats=num_of_seats;
}
public int get_num_of_seats() {
    return num_of_seats;
}
public void set_num_of_seats(int num_of_seats) {
    this.num_of_seats= num_of_seats;
}

    @Override
    public double calc_price(int days) {
        return days * get_base_rental_price() * num_of_seats;
    }
    


























}