package com.MonprojetSup.MonprojetSup.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.MonprojetSup.MonprojetSup.service.ResponsableStocksService;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/ResponsableStocksx")
public class ResponsableStocksController {
    private final ResponsableStocksService responsableStocksService;

}
