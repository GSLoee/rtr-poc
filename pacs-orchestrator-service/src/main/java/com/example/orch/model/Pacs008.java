package com.example.orch.model;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

import java.math.BigDecimal;
import java.util.List;

@XmlRootElement(name = "Pacs008")
@XmlAccessorType(XmlAccessType.FIELD)
public class Pacs008 {
    @XmlElement(name = "MsgId")
    private String msgId;
    @XmlElement(name = "CreDtTm")
    private String creDtTm;
    @XmlElement(name = "NbOfTxs")
    private String nbOfTxs;
    @XmlElement(name = "SttlmMtd")
    private String sttlmMtd;
    @XmlElement(name = "ClrSys_Cd")
    private String clrSysCd;
    @XmlElement(name = "IntrBkSttlmAmt")
    private BigDecimal intrBkSttlmAmt;
    @XmlElement(name = "IntrBkSttlmAmt_Ccy")
    private String intrBkSttlmAmtCcy;
    @XmlElement(name = "IntrBkSttlmDt")
    private String intrBkSttlmDt;
    @XmlElement(name = "Tx")
    private List<Transaction> transactions;

    public String getMsgId() { return msgId; }
    public void setMsgId(String msgId) { this.msgId = msgId; }
    public String getCreDtTm() { return creDtTm; }
    public void setCreDtTm(String creDtTm) { this.creDtTm = creDtTm; }
    public String getNbOfTxs() { return nbOfTxs; }
    public void setNbOfTxs(String nbOfTxs) { this.nbOfTxs = nbOfTxs; }
    public String getSttlmMtd() { return sttlmMtd; }
    public void setSttlmMtd(String sttlmMtd) { this.sttlmMtd = sttlmMtd; }
    public String getClrSysCd() { return clrSysCd; }
    public void setClrSysCd(String clrSysCd) { this.clrSysCd = clrSysCd; }
    public BigDecimal getIntrBkSttlmAmt() { return intrBkSttlmAmt; }
    public void setIntrBkSttlmAmt(BigDecimal intrBkSttlmAmt) { this.intrBkSttlmAmt = intrBkSttlmAmt; }
    public String getIntrBkSttlmAmtCcy() { return intrBkSttlmAmtCcy; }
    public void setIntrBkSttlmAmtCcy(String intrBkSttlmAmtCcy) { this.intrBkSttlmAmtCcy = intrBkSttlmAmtCcy; }
    public String getIntrBkSttlmDt() { return intrBkSttlmDt; }
    public void setIntrBkSttlmDt(String intrBkSttlmDt) { this.intrBkSttlmDt = intrBkSttlmDt; }
    public List<Transaction> getTransactions() { return transactions; }
    public void setTransactions(List<Transaction> transactions) { this.transactions = transactions; }

    @XmlAccessorType(XmlAccessType.FIELD)
    public static class Transaction {
        @XmlElement(name = "EndToEndId")
        private String endToEndId;
        @XmlElement(name = "UETR")
        private String uetr;
        @XmlElement(name = "TxId")
        private String txId;
        @XmlElement(name = "LclInstrm_Prtry")
        private String lclInstrmPrtry;
        @XmlElement(name = "CtgyPurp_Cd")
        private String ctgyPurpCd;
        @XmlElement(name = "InstdAmt")
        private BigDecimal instdAmt;
        @XmlElement(name = "InstdAmt_Ccy")
        private String instdAmtCcy;
        @XmlElement(name = "ChrgBr")
        private String chrgBr;
        @XmlElement(name = "InstgAgt_MmbId")
        private String instgAgtMmbId;
        @XmlElement(name = "InstdAgt_MmbId")
        private String instdAgtMmbId;
        @XmlElement(name = "Dbtr_Nm")
        private String dbtrNm;
        @XmlElement(name = "Dbtr_CtryOfRes")
        private String dbtrCtryOfRes;
        @XmlElement(name = "Dbtr_PstlAdr_TwnNm")
        private String dbtrPstlAdrTwnNm;
        @XmlElement(name = "Dbtr_PstlAdr_Ctry")
        private String dbtrPstlAdrCtry;
        @XmlElement(name = "DbtrAcct_Id_Othr_Id")
        private String dbtrAcctIdOthrId;
        @XmlElement(name = "DbtrAgt_MmbId")
        private String dbtrAgtMmbId;
        @XmlElement(name = "CdtrAgt_MmbId")
        private String cdtrAgtMmbId;
        @XmlElement(name = "Cdtr_Nm")
        private String cdtrNm;
        @XmlElement(name = "Cdtr_CtryOfRes")
        private String cdtrCtryOfRes;
        @XmlElement(name = "Cdtr_PstlAdr_TwnNm")
        private String cdtrPstlAdrTwnNm;
        @XmlElement(name = "Cdtr_PstlAdr_Ctry")
        private String cdtrPstlAdrCtry;
        @XmlElement(name = "CdtrAcct_Id_Othr_Id")
        private String cdtrAcctIdOthrId;

        public String getEndToEndId() { return endToEndId; }
        public void setEndToEndId(String endToEndId) { this.endToEndId = endToEndId; }
        public String getUetr() { return uetr; }
        public void setUetr(String uetr) { this.uetr = uetr; }
        public String getTxId() { return txId; }
        public void setTxId(String txId) { this.txId = txId; }
        public String getLclInstrmPrtry() { return lclInstrmPrtry; }
        public void setLclInstrmPrtry(String lclInstrmPrtry) { this.lclInstrmPrtry = lclInstrmPrtry; }
        public String getCtgyPurpCd() { return ctgyPurpCd; }
        public void setCtgyPurpCd(String ctgyPurpCd) { this.ctgyPurpCd = ctgyPurpCd; }
        public BigDecimal getInstdAmt() { return instdAmt; }
        public void setInstdAmt(BigDecimal instdAmt) { this.instdAmt = instdAmt; }
        public String getInstdAmtCcy() { return instdAmtCcy; }
        public void setInstdAmtCcy(String instdAmtCcy) { this.instdAmtCcy = instdAmtCcy; }
        public String getChrgBr() { return chrgBr; }
        public void setChrgBr(String chrgBr) { this.chrgBr = chrgBr; }
        public String getInstgAgtMmbId() { return instgAgtMmbId; }
        public void setInstgAgtMmbId(String instgAgtMmbId) { this.instgAgtMmbId = instgAgtMmbId; }
        public String getInstdAgtMmbId() { return instdAgtMmbId; }
        public void setInstdAgtMmbId(String instdAgtMmbId) { this.instdAgtMmbId = instdAgtMmbId; }
        public String getDbtrNm() { return dbtrNm; }
        public void setDbtrNm(String dbtrNm) { this.dbtrNm = dbtrNm; }
        public String getDbtrCtryOfRes() { return dbtrCtryOfRes; }
        public void setDbtrCtryOfRes(String dbtrCtryOfRes) { this.dbtrCtryOfRes = dbtrCtryOfRes; }
        public String getDbtrPstlAdrTwnNm() { return dbtrPstlAdrTwnNm; }
        public void setDbtrPstlAdrTwnNm(String dbtrPstlAdrTwnNm) { this.dbtrPstlAdrTwnNm = dbtrPstlAdrTwnNm; }
        public String getDbtrPstlAdrCtry() { return dbtrPstlAdrCtry; }
        public void setDbtrPstlAdrCtry(String dbtrPstlAdrCtry) { this.dbtrPstlAdrCtry = dbtrPstlAdrCtry; }
        public String getDbtrAcctIdOthrId() { return dbtrAcctIdOthrId; }
        public void setDbtrAcctIdOthrId(String dbtrAcctIdOthrId) { this.dbtrAcctIdOthrId = dbtrAcctIdOthrId; }
        public String getDbtrAgtMmbId() { return dbtrAgtMmbId; }
        public void setDbtrAgtMmbId(String dbtrAgtMmbId) { this.dbtrAgtMmbId = dbtrAgtMmbId; }
        public String getCdtrAgtMmbId() { return cdtrAgtMmbId; }
        public void setCdtrAgtMmbId(String cdtrAgtMmbId) { this.cdtrAgtMmbId = cdtrAgtMmbId; }
        public String getCdtrNm() { return cdtrNm; }
        public void setCdtrNm(String cdtrNm) { this.cdtrNm = cdtrNm; }
        public String getCdtrCtryOfRes() { return cdtrCtryOfRes; }
        public void setCdtrCtryOfRes(String cdtrCtryOfRes) { this.cdtrCtryOfRes = cdtrCtryOfRes; }
        public String getCdtrPstlAdrTwnNm() { return cdtrPstlAdrTwnNm; }
        public void setCdtrPstlAdrTwnNm(String cdtrPstlAdrTwnNm) { this.cdtrPstlAdrTwnNm = cdtrPstlAdrTwnNm; }
        public String getCdtrPstlAdrCtry() { return cdtrPstlAdrCtry; }
        public void setCdtrPstlAdrCtry(String cdtrPstlAdrCtry) { this.cdtrPstlAdrCtry = cdtrPstlAdrCtry; }
        public String getCdtrAcctIdOthrId() { return cdtrAcctIdOthrId; }
        public void setCdtrAcctIdOthrId(String cdtrAcctIdOthrId) { this.cdtrAcctIdOthrId = cdtrAcctIdOthrId; }
    }
}

