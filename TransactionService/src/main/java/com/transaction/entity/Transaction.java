package com.transaction.entity;

import com.transaction.Enum.TransactionStatus;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import org.hibernate.annotations.CreationTimestamp;

import java.util.Date;

@Entity
@FieldDefaults(level = AccessLevel.PRIVATE)
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Transaction
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int id;

    String transactionNumber;  // UUID

    @CreationTimestamp
    Date transactionTime;

    @Enumerated(EnumType.STRING)
    TransactionStatus transactionStatus;

//    @ManyToOne
//    @JoinColumn
//    LibraryCard libraryCard;
//
//    @ManyToOne
//    @JoinColumn
//    Book book;

    String bookName;

    String studentEmail;

    String cardNumber;
}
