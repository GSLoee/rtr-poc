package com.example.orch.rules;

import com.example.orch.model.Pacs002;
import com.example.orch.model.Pacs008;
import org.springframework.stereotype.Component;
import org.w3c.dom.Document;

import javax.xml.parsers.DocumentBuilderFactory;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.Marshaller;
import java.util.ArrayList;
import java.util.List;

@Component
public class RuleEngine {

    private final List<Rule> rules;

    public RuleEngine() throws Exception {
        this.rules = JsonRuleLoader.load("rules/iso20022-rules.json");
    }

    public List<String> evaluatePacs008(Pacs008 msg) throws Exception {
        List<String> errors = new ArrayList<>();

        // Basic checks similar to csv service
        int declared = Integer.parseInt(msg.getNbOfTxs() == null ? "0" : msg.getNbOfTxs());
        int actual = msg.getTransactions() == null ? 0 : msg.getTransactions().size();
        if (declared != actual) {
            errors.add("R8: NbOfTxs must equal number of transactions");
        }

        if (msg.getIntrBkSttlmAmt() != null) {
            java.math.BigDecimal sum = java.math.BigDecimal.ZERO;
            for (Pacs008.Transaction t : msg.getTransactions()) {
                if (t.getInstdAmt() != null) sum = sum.add(t.getInstdAmt());
            }
            if (sum.compareTo(msg.getIntrBkSttlmAmt()) != 0) {
                errors.add("R4: IntrBkSttlmAmt must equal sum of Tx settlement amounts");
            }
        }

        for (Pacs008.Transaction t : msg.getTransactions()) {
            if (t.getInstdAmtCcy() != null && !t.getInstdAmtCcy().equals("CAD")) {
                errors.add("D: Settlement currency must be CAD");
                break;
            }
        }

        for (Pacs008.Transaction t : msg.getTransactions()) {
            if (t.getDbtrAcctIdOthrId() == null || t.getCdtrAcctIdOthrId() == null) {
                errors.add("C: Debtor and Creditor accounts mandatory");
                break;
            }
        }

        return errors;
    }
}

