package com.mfba.mfba.controller;
import java.util.*;
public class Mapping {

    public static final Map<String, String> RTA_TO_FUNDTRANS = new HashMap<>();

    static {
        RTA_TO_FUNDTRANS.put("PAN", "panno");
        RTA_TO_FUNDTRANS.put("PAN1", "panno");

        RTA_TO_FUNDTRANS.put("TRXNNO", "trxnno");
        RTA_TO_FUNDTRANS.put("UNQNO", "trxnno");

//        RTA_TO_FUNDTRANS.put("CLIENTCODE", "ClientCode");
//        RTA_TO_FUNDTRANS.put("TD_CUST", "ClientCode");

//        RTA_TO_FUNDTRANS.put("INV_NAME", "InvestorName");
//        RTA_TO_FUNDTRANS.put("INVNAME", "InvestorName");

        RTA_TO_FUNDTRANS.put("FOLIO_NO", "folioNumber");
        RTA_TO_FUNDTRANS.put("TD_ACNO", "folioNumber");

        RTA_TO_FUNDTRANS.put("SCHEME", "SchemeName");
        RTA_TO_FUNDTRANS.put("FUNDDESC", "SchemeName");

        RTA_TO_FUNDTRANS.put("PRODCODE", "RTCode");
        RTA_TO_FUNDTRANS.put("FMCODE", "RTCode");

        RTA_TO_FUNDTRANS.put("SCHEMEISIN", "ISIN");

        RTA_TO_FUNDTRANS.put("TRADDATE", "Trans_Date");
        RTA_TO_FUNDTRANS.put("TD_TRD", "Trans_Date");

//        RTA_TO_FUNDTRANS.put("POSTDATE", "Post_Date");
//        RTA_TO_FUNDTRANS.put("TD_POSTDT", "Post_Date");

        RTA_TO_FUNDTRANS.put("TRXN_NATUR", "Trxn_Nature");
        RTA_TO_FUNDTRANS.put("TRDESC", "Trxn_Nature");

//        RTA_TO_FUNDTRANS.put("TRXN_NATURE", "Trans_Desc");
//        RTA_TO_FUNDTRANS.put("TD_TRDESC", "Trans_Desc");

        RTA_TO_FUNDTRANS.put("UNITS", "Trans_Qty");
        RTA_TO_FUNDTRANS.put("TD_UNITS", "Trans_Qty");

        RTA_TO_FUNDTRANS.put("PURPRICE", "Trans_Rate");
        RTA_TO_FUNDTRANS.put("TD_POP", "Trans_Rate");

        RTA_TO_FUNDTRANS.put("AMOUNT", "Trans_Amount");
        RTA_TO_FUNDTRANS.put("TD_AMT", "Trans_Amount");

        RTA_TO_FUNDTRANS.put("STT", "STT");
        RTA_TO_FUNDTRANS.put("LOAD", "Load");
        RTA_TO_FUNDTRANS.put("LOAD1", "Load");

//        RTA_TO_FUNDTRANS.put("NAV", "NAV");
//        RTA_TO_FUNDTRANS.put("TD_NAV", "NAV");

//        RTA_TO_FUNDTRANS.put("NAVDATE", "NAV_Date");
//        RTA_TO_FUNDTRANS.put("TD_NAVDT", "NAV_Date");

        RTA_TO_FUNDTRANS.put("BROKCODE", "ARNCODE");
        RTA_TO_FUNDTRANS.put("TD_AGENT", "ARNCODE");

//        RTA_TO_FUNDTRANS.put("ARN_NO", "ARNCode");
//        RTA_TO_FUNDTRANS.put("TD_ARNNO", "ARNCode");

        RTA_TO_FUNDTRANS.put("EUIN", "EUIN");
        RTA_TO_FUNDTRANS.put("TD_EUIN", "EUIN");

        RTA_TO_FUNDTRANS.put("SUBBROKER", "Sub_Broker");
        RTA_TO_FUNDTRANS.put("TD_BRANCH", "Branch");
        RTA_TO_FUNDTRANS.put("BRANCH", "Branch");

        RTA_TO_FUNDTRANS.put("CHEQUE_NO", "ChequeNo");
        RTA_TO_FUNDTRANS.put("TD_CHQNO", "ChequeNo");

        RTA_TO_FUNDTRANS.put("CHEQUE_DATE", "ChequeDate");
        RTA_TO_FUNDTRANS.put("TD_CHQDT", "ChequeDate");

        RTA_TO_FUNDTRANS.put("BANK_NAME", "BankName");
        RTA_TO_FUNDTRANS.put("TD_BANK", "BankName");

        RTA_TO_FUNDTRANS.put("PAY_MODE", "PaymentMode");
        RTA_TO_FUNDTRANS.put("TD_PAYMODE", "PaymentMode");

        RTA_TO_FUNDTRANS.put("STATUS", "TransactionStatus");
        RTA_TO_FUNDTRANS.put("TD_STATUS", "TransactionStatus");

//        RTA_TO_FUNDTRANS.put("REVERSAL", "ReversalFlag");
//        RTA_TO_FUNDTRANS.put("TD_REVFLAG", "ReversalFlag");

        RTA_TO_FUNDTRANS.put("RTA", "Registrar");
        RTA_TO_FUNDTRANS.put("AMC_CODE", "AMCCode");

        RTA_TO_FUNDTRANS.put("STAMP_DUTY", "Stamp_Duty");
        RTA_TO_FUNDTRANS.put("STAMPDUTY", "Stamp_Duty");
        RTA_TO_FUNDTRANS.put("TRFLAG", "TrFlag");

        RTA_TO_FUNDTRANS.put("TD_POP", "TD_POP");

        RTA_TO_FUNDTRANS.put("TAX_STATUS", "Tax_status");
        RTA_TO_FUNDTRANS.put("STATUS", "Tax_status");
    }
}
