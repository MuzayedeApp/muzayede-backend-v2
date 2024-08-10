package com.cengo.muzayedebackendv2.service;

import com.cengo.muzayedebackendv2.domain.entity.Offer;
import com.cengo.muzayedebackendv2.repository.OfferRepository;
import com.cengo.muzayedebackendv2.service.base.BaseEntityService;
import org.springframework.stereotype.Service;

@Service
public class OfferService extends BaseEntityService<Offer, OfferRepository> {

    protected OfferService(OfferRepository repository) {
        super(repository);
    }
}
