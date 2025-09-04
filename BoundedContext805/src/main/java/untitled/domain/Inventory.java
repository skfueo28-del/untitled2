package untitled.domain;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.time.LocalDate;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Map;
import javax.persistence.*;
import lombok.Data;
import untitled.BoundedContext805Application;

@Entity
@Table(name = "Inventory_table")
@Data
//<<< DDD / Aggregate Root
public class Inventory {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    public static InventoryRepository repository() {
        InventoryRepository inventoryRepository = BoundedContext805Application.applicationContext.getBean(
            InventoryRepository.class
        );
        return inventoryRepository;
    }

    //<<< Clean Arch / Port Method
    public static void decreaseStock(Shippingcomplete shippingcomplete) {
        //implement business logic here:

        /** Example 1:  new item 
        Inventory inventory = new Inventory();
        repository().save(inventory);

        Inventorydecreased inventorydecreased = new Inventorydecreased(inventory);
        inventorydecreased.publishAfterCommit();
        */

        /** Example 2:  finding and process
        
        // if shippingcomplete.cjlogisId exists, use it
        
        // ObjectMapper mapper = new ObjectMapper();
        // Map<, Object> deliveryMap = mapper.convertValue(shippingcomplete.getCjlogisId(), Map.class);

        repository().findById(shippingcomplete.get???()).ifPresent(inventory->{
            
            inventory // do something
            repository().save(inventory);

            Inventorydecreased inventorydecreased = new Inventorydecreased(inventory);
            inventorydecreased.publishAfterCommit();

         });
        */

    }
    //>>> Clean Arch / Port Method

}
//>>> DDD / Aggregate Root
