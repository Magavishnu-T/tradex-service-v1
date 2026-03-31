package com.live.stock.tracker.tradex;

import org.apache.camel.CamelContext;
import org.apache.camel.EndpointInject;
import org.apache.camel.ProducerTemplate;
import org.apache.camel.builder.AdviceWith;
import org.apache.camel.component.mock.MockEndpoint;
import org.apache.camel.test.spring.junit5.CamelSpringBootTest;
import org.apache.camel.test.spring.junit5.EnableRouteCoverage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.test.context.SpringBootTest;
// import org.springframework.kafka.test.context.EmbeddedKafka;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.annotation.DirtiesContext.ClassMode;
import org.wiremock.spring.ConfigureWireMock;
import org.wiremock.spring.EnableWireMock;
import org.wiremock.spring.InjectWireMock;

import com.github.tomakehurst.wiremock.WireMockServer;
import com.github.tomakehurst.wiremock.common.ConsoleNotifier;
import com.github.tomakehurst.wiremock.core.WireMockConfiguration;

// @EmbeddedKafka(partitions = 1, brokerProperties = { "listener=PLAINTEXT://localhost:9092",
// 		"port=9092" }, kraft = false, topics = { "${kafka.topic}" })
@SpringBootTest(classes = TradexApplication.class)
@CamelSpringBootTest
@EnableRouteCoverage
@EnableAutoConfiguration
@EnableWireMock({
		@ConfigureWireMock(name = "tradex-service")
})
@DirtiesContext(classMode = ClassMode.AFTER_EACH_TEST_METHOD)
class TradexApplicationTests {

	@Autowired
	private CamelContext camelContext;

	@Autowired
	private ProducerTemplate producerTemplate;

	@InjectWireMock("tradex-service")
	WireMockServer wireMock;

	@EndpointInject("mock:mock")
	protected MockEndpoint responseMock;

	@BeforeEach
	public void setup() {
		wireMock = new WireMockServer(
				WireMockConfiguration.options().port(8081)
						.notifier(new ConsoleNotifier(true)));
		wireMock.start();
		// camelContext.start();
	}

	@AfterEach
	void tearDown() {
		wireMock.stop();
	}

	@Test
	public void testWatchList() throws Exception {
		AdviceWith.adviceWith(this.camelContext, "watchlist", r -> {
			r.replaceFromWith("direct:start");
		});
		AdviceWith.adviceWith(this.camelContext, "loadStockMaster", r -> {
			r.replaceFromWith("direct:loadStockMaster");
		});

		this.producerTemplate.sendBody("direct:start", null);
		// EmployeeDetails avro = (EmployeeDetails) ((Exchange)
		// this.kafka.getExchanges().get(0))
		// .getIn()
		// .getBody(EmployeeDetails.class);

		// assertEquals("Jane", avro.getFirstName());
		// assertEquals("Smith", avro.getLastName());
		// assertEquals("jane.smith@example.com", avro.getEmail());

	}
}