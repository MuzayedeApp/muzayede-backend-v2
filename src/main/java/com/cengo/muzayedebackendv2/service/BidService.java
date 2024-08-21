package com.cengo.muzayedebackendv2.service;

import com.cengo.muzayedebackendv2.domain.entity.Bid;
import com.cengo.muzayedebackendv2.domain.response.bid.BidLotResponse;
import com.cengo.muzayedebackendv2.mapper.BidMapper;
import com.cengo.muzayedebackendv2.repository.BidRepository;
import com.cengo.muzayedebackendv2.service.base.BaseEntityService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class BidService extends BaseEntityService<Bid, BidRepository> {

    private final BidMapper bidMapper;

    protected BidService(BidRepository repository, BidMapper bidMapper) {
        super(repository);
        this.bidMapper = bidMapper;
    }

    public void saveAllBids(List<Bid> newBids) {
        saveAll(newBids);
    }

    public List<BidLotResponse> getAllBidsByLotId(UUID lotId) {
        return getRepository().findAllByLotIdOrderByCreateDate(lotId).stream().map(bidMapper::convertToBidLotResponse).toList();
    }
}
