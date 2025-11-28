package com.MonprojetSup.MonprojetSup.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.MonprojetSup.MonprojetSup.repository.ResponsableStocksRepository;

@Service
@RequiredArgsConstructor
public class ResponsableStocksService {
    private ResponsableStocksRepository responsableStocksRepository;
}
