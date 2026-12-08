package com.it342G02.service;

import org.springframework.stereotype.Service;
import com.it342G02.Repository.XpLedgerRepository;
import com.it342G02.entity.XpLedgerEntity;

@Service
public class XpLedgerService extends AbstractCrudService<XpLedgerEntity> {
    public XpLedgerService(XpLedgerRepository repository) {
        super(repository, "xpLedgerId", "XP ledger entry");
    }
}