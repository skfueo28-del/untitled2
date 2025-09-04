package untitled.domain;

import java.util.*;
import lombok.*;
import untitled.domain.*;
import untitled.infra.AbstractEvent;

@Data
@ToString
public class Shippingcomplete extends AbstractEvent {

    private Long id;
    private Long orderid;
    private String userid;
    private String status;
    private Long productid;
    private Integer qty;
}
