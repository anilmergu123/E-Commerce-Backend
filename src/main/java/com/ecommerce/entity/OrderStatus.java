package com.ecommerce.entity;

import jakarta.persistence.Enumerated;

public enum OrderStatus {
    CREATED,
    PAID,
    CANCELLED
}
