package com.hilton.hotel.domain;

import jakarta.persistence.Table;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Builder
@Table(name="guests")
@Getter
@Setter
public class Guest {
}
