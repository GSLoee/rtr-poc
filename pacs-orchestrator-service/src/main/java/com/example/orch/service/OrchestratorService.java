package com.example.orch.service;

import org.springframework.stereotype.Service;

import com.example.orch.model.Pacs002;
import com.example.orch.model.Pacs008;
import com.example.orch.rules.RuleEngine;

import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.Marshaller;
import jakarta.xml.bind.Unmarshaller;
import java.io.StringReader;
import java.io.StringWriter;
import java.util.List;

@Service
public class OrchestratorService {

    private final RuleEngine ruleEngine;

    public OrchestratorService(RuleEngine ruleEngine) {
        this.ruleEngine = ruleEngine;
    }

    public String validateAndRespond(String pacsXml) throws Exception {
        // Unmarshal to Pacs008
        JAXBContext ctx = JAXBContext.newInstance(Pacs008.class);
        Unmarshaller u = ctx.createUnmarshaller();
        Object obj = u.unmarshal(new StringReader(pacsXml));
        if (!(obj instanceof Pacs008)) {
            return "<Pacs002><Status>RJCT</Status><Reasons><Reason>Invalid PACS.008</Reason></Reasons></Pacs002>";
        }
        Pacs008 msg = (Pacs008) obj;

        // Run rule engine
        List<String> errors = ruleEngine.evaluatePacs008(msg);
        if (!errors.isEmpty()) {
            Pacs002 negative = Pacs002.fromErrors(errors);
            return marshal(negative);
        }

        // If valid return positive PACS.002 (ACCP)
        Pacs002 positive = new Pacs002();
        positive.setStatus("ACCP");
        return marshal(positive);
    }

    private String marshal(Object obj) throws Exception {
        JAXBContext ctx = JAXBContext.newInstance(obj.getClass());
        Marshaller m = ctx.createMarshaller();
        m.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, Boolean.TRUE);
        StringWriter sw = new StringWriter();
        m.marshal(obj, sw);
        return sw.toString();
    }
}

