package com.example.metarapp.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "subscriptions", schema = "metarscheme")
public class SubscriptionsEntity {
    @Id
    @Column(name = "icao_code")
    private String icaoCode;
    @Column(name = "active_subscription")
    private boolean activeSubscription;

    public String getIcao_code() {
        return icaoCode;
    }

    public void setIcao_code(String icaoCode) {
        this.icaoCode = icaoCode;
    }

    public boolean getActive_subscription() {
        return activeSubscription;
    }

    public void setActive_subscription(boolean activeSubscription) {
        this.activeSubscription = activeSubscription;
    }
}
