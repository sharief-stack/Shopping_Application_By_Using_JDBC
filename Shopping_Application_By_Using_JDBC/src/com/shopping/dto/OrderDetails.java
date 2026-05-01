package com.shopping.dto;

public class OrderDetails {

	private int orderid;
	private int customerid;
	private int productid;
	private int producyquantity;
	private String orderaddress;
	private String orderdate;

	public OrderDetails() {
	}

	public OrderDetails(int orderid, int customerid, int productid, int producyquantity, String orderaddress,
			String orderdate) {

		this.orderid = orderid;
		this.customerid = customerid;
		this.productid = productid;
		this.producyquantity = producyquantity;
		this.orderaddress = orderaddress;
		this.orderdate = orderdate;
	}

	

	public int getOrderid() {
		return orderid;
	}

	public void setOrderid(int orderid) {
		this.orderid = orderid;
	}

	public int getCustomerid() {
		return customerid;
	}

	public void setCustomerid(int customerid) {
		this.customerid = customerid;
	}

	public int getProductid() {
		return productid;
	}

	public void setProductid(int productid) {
		this.productid = productid;
	}

	public int getProducyquantity() {
		return producyquantity;
	}

	public void setProducyquantity(int producyquantity) {
		this.producyquantity = producyquantity;
	}

	public String getOrderaddress() {
		return orderaddress;
	}

	public void setOrderaddress(String orderaddress) {
		this.orderaddress = orderaddress;
	}

	public String getOrderdate() {
		return orderdate;
	}

	public void setOrderdate(String orderdate) {
		this.orderdate = orderdate;
	}

	public void orderdisplay() {
		System.out.println("Order_Id:" + getOrderid());
		System.out.println("Customer_Id:" + getCustomerid());
		System.out.println("Product_Id:" + getProductid());
		System.out.println("Order_Address:" + getOrderaddress());
		System.out.println("Order_Date:" + getOrderdate());

	}

	@Override
	public String toString() {
		return "Order_Details [orderid=" + orderid + ", customerid=" + customerid + ", productid=" + productid
				+ ", producyquantity=" + producyquantity + ", orderaddress=" + orderaddress + ", orderdate=" + orderdate
				+ "]";
	}

}
