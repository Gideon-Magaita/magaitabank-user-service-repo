package com.magaita.userservice.dto;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserStatisticsDTO {

    private long totalUsers;
    private long activeUsers;
    private long inactiveUsers;
    private long totalAccounts;
    private long averageAccountPerUser;
    private long customersCount;
    private long adminsCount;

}
