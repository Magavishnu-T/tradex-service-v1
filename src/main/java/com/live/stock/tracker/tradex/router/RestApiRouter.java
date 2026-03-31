package com.live.stock.tracker.tradex.router;

import static com.live.stock.tracker.tradex.constants.GlobalConstants.COUNTRY;

import java.util.Map;

import org.apache.camel.CamelContext;
import org.apache.camel.Exchange;
import org.apache.camel.LoggingLevel;
import org.apache.camel.builder.RouteBuilder;
import org.apache.camel.http.base.HttpOperationFailedException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import tradex.json.model.InstrumentList;

@Component
public class RestApiRouter extends RouteBuilder {

    @Autowired
    private CamelContext camelContext;

    @Value("${twelvedata.url}")
    private String twelveDataUrl;

    @Value("${twelvedata.apikey}")
    private String twelveDataApiKey;

    @Override
    public void configure() throws Exception {

        onException(HttpOperationFailedException.class)
            .onWhen(simple("${routeId}").in("loadStockMaster"))
            .log(LoggingLevel.ERROR, "Exception Occured on ${routeId}: ${exception.message}")
            .handled(true)
            .setHeader(Exchange.CONTENT_TYPE, constant("application/json"))
            .setHeader(Exchange.HTTP_RESPONSE_CODE, constant(400))
            .setBody(simple("{\"error\": \"${exception.message}\"}"))
            .end();

        from("direct:getCommodities")
                .routeId("getCommodities")
                // .to("log:tradex.getCommodities.receiveData?level=INFO&showAll=true")
                // .removeProperties("*")
                // .removeHeaders("Camel*")
                // .setHeader("Authorization", constant("apikey be601dadb67a440fa267637910fd5a7f"))
                .to("log:tradex.getCommodities.request?level=INFO&showAll=true");
        // .to("")
        // .transform().method("tradexMapper", "mapCommoditiesResponse")
        // .to("tra");

        from("direct:getQuotes")
                .routeId("getQuotesApi")
                .to("log:tradex.getQuotesApi.receiveData?level=INFO&showAll=true")
                .removeProperties("*")
                .removeHeaders("Camel*")
                .setHeader("Authorization", constant("apikey " + twelveDataApiKey))
                .setHeader(Exchange.HTTP_QUERY, simple("${headers.symbol}"))
                .to("log:tradex.getQuotesApi.request?level=INFO&showAll=true")
                .toD(twelveDataUrl + "/quote")
                .to("log:tradex.getQuotesApi.response?level=INFO&showAll=true")
                .unmarshal().json(Map.class)
                .removeProperties("*")
                .removeHeaders("Camel*");

        from("timer:watchlist?delay=5000&period=60000") // every 60 sec
                .routeId("watchlist")
                // .transform().method("tradexMapper", "fetchSymbols")
                .setHeader("symbol", constant("symbol=MSFT,AAPL,TSLA,GOOG,META,NVDA,AMZN"))
                .to("direct:getQuotes")
                .transform().method("tradexMapper", "mapWatchlists")
                .filter(simple("${body} != null"))
                    .split().body()
                        .to("seda:notifyWatchList?exchangePattern=InOnly")
                    .end()
                .end()
                .to("log:tradex.watchlist.timer.completed?level=INFO&showAll=true");

        from("timer:loadStockMaster?repeatCount=1&delay=1000")
                .routeId("loadStockMaster")
                .streamCache("false")
                .setHeader(Exchange.HTTP_METHOD, constant("GET"))
                .setHeader(Exchange.HTTP_QUERY, constant("country=" + COUNTRY))
                .setHeader("Authorization", constant("apikey " + twelveDataApiKey))
                .to("log:tradex.loadStockMaster.request?level=INFO&showAll=true")
                .to(twelveDataUrl + "/stocks")
                .to("log:tradex.loadStockMaster.response?level=DEBUG&showHeaders=true&showBody=false&showBodyType=false")
                .unmarshal().json(InstrumentList.class)
                .transform().method("tradexMapper", "mapInstrumentList")
                .to("log:tradex.loadStockMaster.stored.successfully?level=INFO&showHeaders=true&showBody=false&showBodyType=false");
    }

}
