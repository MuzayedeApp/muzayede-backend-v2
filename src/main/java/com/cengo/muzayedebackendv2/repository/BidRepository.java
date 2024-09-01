package com.cengo.muzayedebackendv2.repository;

import com.cengo.muzayedebackendv2.domain.entity.Bid;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface BidRepository extends JpaRepository<Bid, UUID> {
    List<Bid> findAllByLotIdOrderByCreateDate(UUID lotId);

    List<Bid> findAllByOfferId(UUID offerId);

    long countByLotId(UUID lotId);
}
