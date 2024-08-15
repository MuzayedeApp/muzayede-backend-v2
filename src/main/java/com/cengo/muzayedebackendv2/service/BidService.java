package com.cengo.muzayedebackendv2.service;

import com.cengo.muzayedebackendv2.domain.entity.Bid;
import com.cengo.muzayedebackendv2.repository.BidRepository;
import com.cengo.muzayedebackendv2.service.base.BaseEntityService;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class BidService extends BaseEntityService<Bid, BidRepository> {

    protected BidService(BidRepository repository) {
        super(repository);
    }

    public Bid getBidById(UUID id) {
        return getById(id);
    }
}
