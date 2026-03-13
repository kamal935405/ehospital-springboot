package com.EhospitalApp.models;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Objects;

@SuppressWarnings("serial")
public class TranCounterReceiptId implements Serializable{
	
	private BigDecimal receiptNo;
    private Integer receiptYear;
    private String cashBook;
	public BigDecimal getReceiptNo() {
		return receiptNo;
	}
	public void setReceiptNo(BigDecimal receiptNo) {
		this.receiptNo = receiptNo;
	}
	public Integer getReceiptYear() {
		return receiptYear;
	}
	public void setReceiptYear(Integer receiptYear) {
		this.receiptYear = receiptYear;
	}
	public String getCashBook() {
		return cashBook;
	}
	public void setCashBook(String cashBook) {
		this.cashBook = cashBook;
	}
	
	public TranCounterReceiptId() {
		super();
		// TODO Auto-generated constructor stub
	}
    
	
	// Constructor
    public TranCounterReceiptId(BigDecimal receiptNo, Integer receiptYear, String cashBook) {
        this.receiptNo = receiptNo;
        this.receiptYear = receiptYear;
        this.cashBook = cashBook;
    }

    // equals() and hashCode()
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        TranCounterReceiptId that = (TranCounterReceiptId) o;
        return Objects.equals(receiptNo, that.receiptNo) &&
               Objects.equals(receiptYear, that.receiptYear) &&
               Objects.equals(cashBook, that.cashBook);
    }

    @Override
    public int hashCode() {
        return Objects.hash(receiptNo, receiptYear, cashBook);
    }
    
    

}
