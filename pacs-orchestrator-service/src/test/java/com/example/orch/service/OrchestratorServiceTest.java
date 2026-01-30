package com.example.orch.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.junit.jupiter.api.Assertions.*;

import com.example.orch.rules.RuleEngine;

@ExtendWith(MockitoExtension.class)
public class OrchestratorServiceTest {

    @Mock
    private RuleEngine ruleEngine;

    private OrchestratorService orchestratorService;

    @BeforeEach
    public void setup() {
        orchestratorService = new OrchestratorService(ruleEngine);
    }

    @Test
    public void testValidPacsReturnsAccp() throws Exception {
        String xml = "<Pacs008><NbOfTxs>1</NbOfTxs><IntrBkSttlmAmt>100.00</IntrBkSttlmAmt><Transaction><EndToEndId>E1</EndToEndId><InstdAmt>100.00</InstdAmt><InstdAmtCcy>CAD</InstdAmtCcy><DbtrAcctIdOthrId>123-1</DbtrAcctIdOthrId><CdtrAcctIdOthrId>321-1</CdtrAcctIdOthrId></Transaction></Pacs008>";
        String resp = orchestratorService.validateAndRespond(xml);
        assertTrue(resp.contains("ACCP"));
    }

    @Test
    public void testInvalidPacsReturnsRjct() throws Exception {
        String xml = "<Pacs008><NbOfTxs>2</NbOfTxs><IntrBkSttlmAmt>100.00</IntrBkSttlmAmt><Transaction><EndToEndId>E1</EndToEndId><InstdAmt>100.00</InstdAmt><InstdAmtCcy>USD</InstdAmtCcy><DbtrAcctIdOthrId>123-1</DbtrAcctIdOthrId><CdtrAcctIdOthrId>321-1</CdtrAcctIdOthrId></Transaction></Pacs008>";
        String resp = orchestratorService.validateAndRespond(xml);
        assertTrue(resp.contains("RJCT") || resp.contains("R4") || resp.contains("D"));
    }
}
