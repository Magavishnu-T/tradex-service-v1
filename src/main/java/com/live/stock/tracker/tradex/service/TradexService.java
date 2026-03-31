package com.live.stock.tracker.tradex.service;

import java.util.List;

import com.live.stock.tracker.tradex.dto.InstrumentDTO;
import com.live.stock.tracker.tradex.dto.WatchListDTO;

public interface TradexService {

    public void saveInstrumentList(List<InstrumentDTO> instrumentDTOList) throws Exception;

    public List<String> getAllSymbols() throws Exception;

    public List<WatchListDTO> saveWatchList(List<WatchListDTO> watchListDTOs) throws Exception;


}