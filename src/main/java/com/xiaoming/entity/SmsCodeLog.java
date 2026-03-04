package com.xiaoming.entity;

import com.xiaoming.common.BaseEntity;
import com.xiaoming.enums.SmsUsageTypeEnum;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@Builder
@Entity
@Table(name = "sys_sms_code_log")
public class SmsCodeLog extends BaseEntity {

    @Column(nullable = false, length = 20)
    private String phone;

    @Column(nullable = false, length = 10)
    private String code;

    @Column(nullable = false, length = 20)
    @Enumerated(EnumType.STRING)
    private SmsUsageTypeEnum usageType;

    @Column(nullable = false)
    private boolean used = false;

    /**
     * Expiration time (SMS code is valid for 15 minutes by default)
     */
    @Column(nullable = false)
    private LocalDateTime expireTime;

    // IP address of the request (for anti-abuse)
    @Column(length = 50)
    private String ipAddress;

    // Time when code was used (null if not used)
    @Column(name = "used_time")
    private LocalDateTime usedTime;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;
}
