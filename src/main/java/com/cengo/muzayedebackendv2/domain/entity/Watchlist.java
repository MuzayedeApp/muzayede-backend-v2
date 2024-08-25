package com.cengo.muzayedebackendv2.domain.entity;

import com.cengo.muzayedebackendv2.domain.entity.base.BaseEntity;
import com.cengo.muzayedebackendv2.validation.annotation.UniqueLotAndUserId;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "watchlist")
@UniqueLotAndUserId // burada mı validator'da mı
public class Watchlist extends BaseEntity {
    // TODO db index
    @Column(name = "user_id")
    private UUID userId;

    @Column(name = "lot_id")
    private UUID lotId;
}