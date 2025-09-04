package untitled.domain;

import java.time.LocalDate;
import java.util.*;
import lombok.Data;
import untitled.infra.AbstractEvent;

@Data
public class Shippingcomplete extends AbstractEvent {

    private Long id;
    private Long orderid;
    private String userid;
    private String status;
    private Long productid;
    private Integer qty;
}
