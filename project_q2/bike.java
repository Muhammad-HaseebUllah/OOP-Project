
package gf.project_q2;
public class bike extends vehicle{
    

public bike(String id , String model , double base_rental_price ){
    super( id ,  model , base_rental_price);
}

    @Override
    public double calc_price(int days) {
      return days * get_base_rental_price();
    }






























        }