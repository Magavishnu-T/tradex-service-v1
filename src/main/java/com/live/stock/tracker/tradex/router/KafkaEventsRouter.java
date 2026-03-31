package com.live.stock.tracker.tradex.router;

import org.apache.camel.CamelContext;
import org.apache.camel.Exchange;
import org.apache.camel.builder.RouteBuilder;
import org.apache.camel.component.kafka.KafkaConstants;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import tradex.json.model.InstrumentList;

@Component
public class KafkaEventsRouter extends RouteBuilder {

    @Autowired
    private CamelContext camelContext;

    @Override
    public void configure() throws Exception {

        from("seda:notifyWatchList")
            .routeId("notifyWatchList")
            // .streamCache("false")
            // .setHeader(KafkaConstants.KEY, constant("GET"))
            // .setHeader("eventCreationTimestamp", simple("${date-with-timezone:now:UTC:yyyy-MM-dd'T'HH:mm:SSSX}"))
            // .to("log:tradex.loadStockMaster.request?level=INFO&showAll=true")
            // .to("log:tradex.loadStockMaster.response?level=DEBUG&showHeaders=true&showBody=false&showBodyType=false")
            // .unmarshal().json(InstrumentList.class)
            // .transform().method("tradexMapper", "mapInstrumentList")
            .to("log:tradex.loadStockMaster.stored.successfully?level=INFO&showHeaders=true&showBody=false&showBodyType=false");
    }
}
