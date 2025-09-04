package untitled.domain;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.time.LocalDate;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Map;
import javax.persistence.*;
import lombok.Data;
import untitled.BoundedContext675Application;
import untitled.domain.Shippingcomplete;
import untitled.domain.Shippingstarted;

@Entity
@Table(name = "Delivery_table")
@Data
//<<< DDD / Aggregate Root
public class Delivery {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private Long orderid;

    private String userid;

    private String status;

    private Long productid;

    private Integer qty;

    public static DeliveryRepository repository() {
        DeliveryRepository deliveryRepository = BoundedContext675Application.applicationContext.getBean(
            DeliveryRepository.class
        );
        return deliveryRepository;
    }

    //<<< Clean Arch / Port Method
    public static void startShip(Ordered ordered) {
        //implement business logic here:

        /** Example 1:  new item 
        Delivery delivery = new Delivery();
        repository().save(delivery);

        Shippingstarted shippingstarted = new Shippingstarted(delivery);
        shippingstarted.publishAfterCommit();
        */

        /** Example 2:  finding and process
        
        // if ordered.pgId exists, use it
        
        // ObjectMapper mapper = new ObjectMapper();
        // Map<, Object> orderMap = mapper.convertValue(ordered.getPgId(), Map.class);

        repository().findById(ordered.get???()).ifPresent(delivery->{
            
            delivery // do something
            repository().save(delivery);

            Shippingstarted shippingstarted = new Shippingstarted(delivery);
            shippingstarted.publishAfterCommit();

         });
        */

    }
    //>>> Clean Arch / Port Method

}
//>>> DDD / Aggregate Root
