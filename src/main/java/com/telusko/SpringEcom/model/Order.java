package com.telusko.SpringEcom.model;

import com.telusko.SpringEcom.model.OrderItem;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Entity(name = "orders")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; //this id is for the table, the primary key

    @Column(unique = true) //I want it to be unique
    private String orderId; //this is for uniqueness of orders, the user may try to search orders on this basis, so in repo we create a method for that
    private String customerName;
    private String email;
    private String status;
    private LocalDate orderDate;
    @OneToMany(mappedBy = "order",cascade = CascadeType.ALL)
    private List<OrderItem> orderItems;
}
//    What does cascade = CascadeType.ALL mean?
//    It means:
//    When you save an Order → all OrderItems get saved
//    When you delete an Order → all OrderItems get deleted
//    When you update an Order → related OrderItems update
//    This is PERFECT for an Order → OrderItem relationship.