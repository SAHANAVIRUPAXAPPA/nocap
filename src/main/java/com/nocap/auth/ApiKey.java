package com.nocap.auth;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "api_keys")
public class ApiKey {

    @Id
    @Column(name = "api_key")
    private String apiKey;

    private String plan;
    private int dailyLimit;
    private int usedToday;

    protected ApiKey() {}

    public ApiKey(String apiKey, Plan plan, int dailyLimit, int usedToday) {
        this.apiKey = apiKey;
        this.plan = plan.name();
        this.dailyLimit = dailyLimit;
        this.usedToday = usedToday;
    }

    public Plan getPlan() {
        return Plan.valueOf(plan);
    }

    public boolean canConsume() {
        return dailyLimit == 0 || usedToday < dailyLimit;
    }

    public void consume() {
        if (dailyLimit != 0) {
            usedToday++;
        }
    }
}
