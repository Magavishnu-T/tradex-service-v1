package com.live.stock.tracker.tradex.service.impl;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.live.stock.tracker.tradex.constants.DBConstants;
import com.live.stock.tracker.tradex.dto.InstrumentDTO;
import com.live.stock.tracker.tradex.dto.WatchListDTO;
import com.live.stock.tracker.tradex.entity.InstrumentEntity;
import com.live.stock.tracker.tradex.entity.WatchListEntity;
import com.live.stock.tracker.tradex.repository.InstrumentRepository;
import com.live.stock.tracker.tradex.repository.WatchListRepository;
import com.live.stock.tracker.tradex.service.TradexService;

@Service
public class TradexServiceImpl implements TradexService {

    private final ModelMapper modelMapper;

    @Value("${app.batch.size}")
    private int batchSize;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Autowired
    private InstrumentRepository instrumentRepository;

    @Autowired
    private WatchListRepository watchListRepository;

    TradexServiceImpl(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    @Override
    @Transactional(transactionManager = "transactionManager")
    public void saveInstrumentList(List<InstrumentDTO> instrumentDTOList) {

        jdbcTemplate.batchUpdate(DBConstants.UPSERT_SQL, instrumentDTOList, batchSize, (ps, dto) -> {
            ps.setString(1, dto.getSymbol());
            ps.setString(2, dto.getName());
            ps.setString(3, dto.getCurrency());
            ps.setString(4, dto.getExchange());
            ps.setString(5, dto.getMicCode());
            ps.setString(6, dto.getCountry());
            ps.setString(7, dto.getType());
            ps.setString(8, dto.getFigiCode());
            ps.setString(9, dto.getCfiCode());
            ps.setString(10, dto.getIsin());
            ps.setString(11, dto.getCusip());
            ps.setString(12, dto.getCreatedBy());
            ps.setString(13, dto.getUpdatedBy());
        });
    }

    @Override
    @Transactional(transactionManager = "transactionManager")
    public List<String> getAllSymbols() throws Exception {
        return instrumentRepository.findAllSymbols()
                .stream()
                .distinct()
                .toList();
    }

    @Override
    @Transactional(transactionManager = "transactionManager")
    public List<WatchListDTO> saveWatchList(List<WatchListDTO> watchListDTOs) throws Exception {
        List<WatchListEntity> entities = watchListDTOs.stream().map(dto -> {
            return modelMapper.map(dto, WatchListEntity.class);
        }).collect(Collectors.toList());
        List<WatchListEntity> persistedEntity = watchListRepository.saveAllAndFlush(entities);

        return persistedEntity.stream().map(entity -> {
            return modelMapper.map(entity, WatchListDTO.class);
        }).collect(Collectors.toList());
    }

}
