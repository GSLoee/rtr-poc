package com.example.orch.model;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

import java.util.List;

@XmlRootElement(name = "Pacs002")
@XmlAccessorType(XmlAccessType.FIELD)
public class Pacs002 {
    @XmlElement(name = "Status")
    private String status;
    @XmlElement(name = "Reasons")
    private List<String> reasons;

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public List<String> getReasons() { return reasons; }
    public void setReasons(List<String> reasons) { this.reasons = reasons; }

    public static Pacs002 fromErrors(List<String> errors) {
        Pacs002 p = new Pacs002();
        p.setStatus("RJCT");
        p.setReasons(errors);
        return p;
    }
}
