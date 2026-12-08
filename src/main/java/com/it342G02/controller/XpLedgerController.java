package com.it342G02.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.it342G02.entity.XpLedgerEntity;
import com.it342G02.service.XpLedgerService;

@RestController
@RequestMapping("/api/xp-ledger")
public class XpLedgerController extends AbstractCrudController<XpLedgerEntity> {
    public XpLedgerController(XpLedgerService service) {
        super(service);
    }
}