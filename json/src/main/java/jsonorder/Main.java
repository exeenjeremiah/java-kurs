package jsonorder;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.List;

public class Main {
    public static void main(String[] args) throws JsonProcessingException {
//        Customer customer = new Customer(1, "Anna Kowalska");
//
//        Item item = new Item(501, "Klawiatura", 1);
//
//        Order order = new Order(1001, "SHIPPED", "149.99", customer, List.of(item));
//
//        List<Order> orders = List.of(order);
//
//        ObjectMapper mapper = new ObjectMapper();
//        try {
//            String json = mapper.writeValueAsString(orders);
//            System.out.println(json);
//        } catch (JsonProcessingException e) {
//            throw new RuntimeException(e);
//        }
//        String json = """
//                [
//                  {
//                    "id": 1001,
//                    "status": "SHIPPED",
//                    "totalAmount": "149.99",
//                    "customer": {
//                      "id": 1,
//                      "name": "Anna Kowalska"
//                    },
//                    "items": [
//                      {
//                        "productId": 501,
//                        "name": "Klawiatura",
//                        "quantity": 1
//                      }
//                    ]
//                  }
//                ]
//                """;
//
//        ObjectMapper mapper = new ObjectMapper();
//        List<Order> orders = mapper.readValue(json, new TypeReference<List<Order>>() {}
//        );
//
//        orders.stream()
//                .flatMap(order -> order.getItems().stream())
//                .map(Item::getName)
//                .forEach(System.out::println);

        String json = """
                {
                    "id": 1001,
                    "status": "SHIPPED",
                    "total_amount": "149.99",
                    "customer": {
                      "id": 1,
                      "name": "Anna Kowalska"
                    },
                    "items": [
                      {
                        "product_id": 501,
                        "name": "Klawiatura",
                        "quantity": 1
                      }
                    ]
                  }
                """;
        ObjectMapper mapper = new ObjectMapper();
        Order order = mapper.readValue(json, Order.class);

        System.out.println(order);
    }
}