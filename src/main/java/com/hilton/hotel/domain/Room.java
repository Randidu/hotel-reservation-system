package com.hilton.hotel.domain;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import javax.swing.*;
import java.math.BigDecimal;
import java.nio.file.LinkOption;
import java.time.LocalDateTime;

@Builder
@Entity
@Table(name = "rooms")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Room {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(name = "room_number",nullable = false,unique = true,length = 10)
    private String roomNumber;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false,length = 20)
    private RoomType type;

    @Column(name = "price_pre_night",nullable = false, precision = 10 ,scale = 2)
    private BigDecimal pricePerNight;

    @Column(nullable = false)
    private Integer capacity;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Builder.Default
    @Enumerated(EnumType.STRING)
    @Column(nullable = false,length = 20)
    private RoomStatus status = RoomStatus.AVAILABLE;

    @CreationTimestamp
    @Column(name = "created_at" ,updatable = false)
    private LocalDateTime createdAt;


}
