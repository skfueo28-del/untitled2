package untitled.domain;

import java.time.LocalDate;
import java.util.*;
import lombok.*;
import untitled.domain.*;
import untitled.infra.AbstractEvent;

//<<< DDD / Domain Event
@Data
@ToString
public class Shippingstarted extends AbstractEvent {

    private Long id;
    private Long orderid;
    private String userid;
    private String status;
    private Long productid;
    private Integer qty;

    public Shippingstarted(Delivery aggregate) {
        super(aggregate);
    }

    public Shippingstarted() {
        super();
    }
}
//>>> DDD / Domain Event
