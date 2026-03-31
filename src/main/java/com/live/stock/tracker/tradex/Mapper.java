package com.live.stock.tracker.tradex;

import static com.live.stock.tracker.tradex.constants.GlobalConstants.TRADEX;
import static com.live.stock.tracker.tradex.utils.CommonUtils.toBigDecimal;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Instant;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

import org.apache.camel.Exchange;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.live.stock.tracker.tradex.dto.InstrumentDTO;
import com.live.stock.tracker.tradex.dto.WatchListDTO;
import com.live.stock.tracker.tradex.model.QuotesInfo;
import com.live.stock.tracker.tradex.service.TradexService;

import tradex.json.model.InstrumentList;

@Component("tradexMapper")
public class Mapper {

    @Autowired
    private ModelMapper modelMapper;

    @Autowired
    private TradexService tradexService;

    public void mapInstrumentList(Exchange exchange) throws Exception {
        InstrumentList body = exchange.getIn().getBody(InstrumentList.class);
        List<InstrumentDTO> instrumentDTOList = Optional.ofNullable(body.getData()).orElse(Collections.emptyList())
                .stream().map(data -> {
                    InstrumentDTO dto = modelMapper.map(data, InstrumentDTO.class);
                    dto.setCreatedBy(TRADEX);
                    dto.setUpdatedBy(TRADEX);
                    return dto;
                }).collect(Collectors.toList());
        tradexService.saveInstrumentList(instrumentDTOList);
    }

    public void mapCommoditiesResponse(Exchange exchange) {

    }

    // public void fetchSymbols(Exchange exchange) throws Exception {
    // List<String> allSymbols = tradexService.getAllSymbols();
    // String query = String.join(",", allSymbols);
    // exchange.getIn().setHeader(Exchange.HTTP_QUERY, query);
    // }

    @SuppressWarnings("unchecked")
    public List<WatchListDTO> mapWatchlists(Exchange exchange) throws Exception {
        Object body = exchange.getIn().getBody();
        if (!(body instanceof Map<?, ?> bodyMap)) {
            return null;
        }
        List<WatchListDTO> watchListDTOs = ((Map<String, QuotesInfo>) bodyMap)
                .values()
                .stream()
                .filter(Objects::nonNull)
                .map(this::mapWatchListDTO)
                .filter(Objects::nonNull)
                .toList();
        if (!watchListDTOs.isEmpty()) {
            return tradexService.saveWatchList(watchListDTOs);
        }
        return null;
    }

    private WatchListDTO mapWatchListDTO(QuotesInfo quotes) {
        try {
            WatchListDTO watchListDTO = new WatchListDTO();

            BigDecimal lastPrice = toBigDecimal(quotes.getClose());
            BigDecimal previousClose = toBigDecimal(quotes.getPreviousClose());

            watchListDTO.setLastPrice(lastPrice);
            watchListDTO.setPreviousClose(previousClose);
            watchListDTO.setMarketOpen(quotes.getIsMarketOpen());
            watchListDTO.setUpdatedOn(Instant.now());

            BigDecimal change = lastPrice.subtract(previousClose); // change = lastPrice - previousClose
            BigDecimal percent = BigDecimal.ZERO;
            if (previousClose.compareTo(BigDecimal.ZERO) != 0) {
                percent = change
                        .divide(previousClose, 6, RoundingMode.HALF_UP) // percent = (change / previousClose) * 100
                        .multiply(BigDecimal.valueOf(100));
            }
            watchListDTO.setChangeValue(change);
            watchListDTO.setPercentChange(percent);
            watchListDTO.setDirection(getArrow(percent));
            watchListDTO.setCreatedBy(TRADEX);
            return watchListDTO;

        } catch (Exception e) {
            return null;
        }
    }

    public String getArrow(BigDecimal percentChange) {
        if (percentChange == null)
            return "NO_CHANGE";
        int direction = percentChange.compareTo(BigDecimal.ZERO);
        if (direction > 0)
            return "UP";
        if (direction < 0)
            return "DOWN";
        return "NO_CHANGE";
    }

}
