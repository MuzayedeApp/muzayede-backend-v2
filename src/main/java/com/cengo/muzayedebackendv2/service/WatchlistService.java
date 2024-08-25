package com.cengo.muzayedebackendv2.service;

import com.cengo.muzayedebackendv2.domain.LotWatchlistResponse;
import com.cengo.muzayedebackendv2.domain.entity.Watchlist;
import com.cengo.muzayedebackendv2.mapper.WatchlistLotResponseMapper;
import com.cengo.muzayedebackendv2.repository.WatchlistRepository;
import com.cengo.muzayedebackendv2.service.base.BaseEntityService;
import com.cengo.muzayedebackendv2.validation.watchlist.AddLotToWatchlistValidator;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class WatchlistService extends BaseEntityService<Watchlist, WatchlistRepository> {
    private final WatchlistLotResponseMapper watchlistLotResponseMapper;

    private final AddLotToWatchlistValidator addLotToWatchlistValidator;

    private final LotService lotService;
    private final AuctionService auctionService;

    public WatchlistService(WatchlistRepository repository, WatchlistLotResponseMapper watchlistLotResponseMapper, AddLotToWatchlistValidator addLotToWatchlistValidator, LotService lotService, AuctionService auctionService) {
        super(repository);
        this.watchlistLotResponseMapper = watchlistLotResponseMapper;
        this.addLotToWatchlistValidator = addLotToWatchlistValidator;
        this.lotService = lotService;
        this.auctionService = auctionService;
    }

    public void deleteById(UUID id) {
        getRepository().deleteById(id);
    }

    public void removeFromWatchlist(UUID userId, UUID lotId) {
        getRepository().deleteByIdAndLotId(userId, lotId);
    }

    public void addLotToWatchlist(UUID lotId, UUID userIid) {
        addLotToWatchlistValidator.validate(new AddLotToWatchlistValidator.Context(lotId));
        Watchlist watchlist = new Watchlist(lotId, userIid);
        save(watchlist);
    }

    public Page<LotWatchlistResponse> getWatchlist(UUID userId, Pageable pageable){
        return getRepository().findAllByUserId(userId, pageable)
                .map(watchlist -> {
                    var lot = lotService.getLotById(watchlist.getLotId());
                    var auction = auctionService.getEntityById(lot.getAuctionId());
                    var auctionLotResponse = lotService.getLotAuctionResponse(lot, userId, auction.isCurrentAuction());
                    return watchlistLotResponseMapper.convetToLotWatchlistResponse(auctionLotResponse);
                });
    }
}

