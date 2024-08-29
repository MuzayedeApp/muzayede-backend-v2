package com.cengo.muzayedebackendv2.repository;

import com.cengo.muzayedebackendv2.domain.entity.Watchlist;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface WatchlistRepository extends JpaRepository<Watchlist, UUID> {

    Page<Watchlist> findAllByUserId(UUID userId, Pageable pageable);

    void deleteByIdAndLotId(UUID userId, UUID lotId);

    boolean existsByUserIdAndLotId(UUID userId, UUID lotId);
}
