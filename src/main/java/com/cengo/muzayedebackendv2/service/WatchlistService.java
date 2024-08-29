package com.cengo.muzayedebackendv2.service;

import com.cengo.muzayedebackendv2.domain.LotUserWatchlistResponse;
import com.cengo.muzayedebackendv2.domain.entity.Watchlist;
import com.cengo.muzayedebackendv2.mapper.UserWatchlistLotResponseMapper;
import com.cengo.muzayedebackendv2.repository.WatchlistRepository;
import com.cengo.muzayedebackendv2.service.base.BaseEntityService;
import com.cengo.muzayedebackendv2.validation.watchlist.AddLotToWatchlistValidator;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.UUID;

@Service
public class WatchlistService extends BaseEntityService<Watchlist, WatchlistRepository> {

    private final AddLotToWatchlistValidator addLotToWatchlistValidator;

    public WatchlistService(WatchlistRepository repository, UserWatchlistLotResponseMapper userWatchlistLotResponseMapper, AddLotToWatchlistValidator addLotToWatchlistValidator, LotService lotService, AuctionService auctionService) {
        super(repository);
        this.addLotToWatchlistValidator = addLotToWatchlistValidator;
    }

    public Page<Watchlist> findAllByUserId(UUID userId, Pageable pageable){
        return getRepository().findAllByUserId(userId, pageable);
    }

    public void deleteById(UUID id) {
        getRepository().deleteById(id);
    }

    public void removeFromWatchlist(UUID lotId, UUID userId) {
        getRepository().deleteByIdAndLotId(userId, lotId);
    }

    public void addLotToWatchlist(UUID lotId, UUID userIid) {
        addLotToWatchlistValidator.validate(new AddLotToWatchlistValidator.Context(lotId));
        Watchlist watchlist = new Watchlist(lotId, userIid);
        save(watchlist);
    }

    public boolean existsByUserIdAndLotId(UUID userId, UUID lotId){
        return getRepository().existsByUserIdAndLotId(userId, lotId);
    }
}

