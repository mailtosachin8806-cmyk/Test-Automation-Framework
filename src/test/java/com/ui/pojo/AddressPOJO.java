package com.ui.pojo;

public class AddressPOJO {

	private String company;
	private String address1;
	private String address2;
	private String city;
	private String postCode;
	private String homePhone;
	private String mobilePhone;
	private String otherInformation;
	public String getCompany() {
		return company;
	}
	@Override
	public String toString() {
		return "AddressPOJO [company=" + company + ", address1=" + address1 + ", address2=" + address2 + ", city="
				+ city + ", postCode=" + postCode + ", homePhone=" + homePhone + ", mobilePhone=" + mobilePhone
				+ ", otherInformation=" + otherInformation + ", addressAlias=" + addressAlias + ", index=" + index
				+ "]";
	}
	public String getAddress1() {
		return address1;
	}
	public AddressPOJO(String company, String address1, String address2, String city, String postCode, String homePhone,
			String mobilePhone, String otherInformation, String addressAlias, int index) {
		super();
		this.company = company;
		this.address1 = address1;
		this.address2 = address2;
		this.city = city;
		this.postCode = postCode;
		this.homePhone = homePhone;
		this.mobilePhone = mobilePhone;
		this.otherInformation = otherInformation;
		this.addressAlias = addressAlias;
		this.index = index;
	}
	public String getAddress2() {
		return address2;
	}
	public String getCity() {
		return city;
	}
	public String getPostCode() {
		return postCode;
	}
	public String getHomePhone() {
		return homePhone;
	}
	public String getMobilePhone() {
		return mobilePhone;
	}
	public String getOtherInformation() {
		return otherInformation;
	}
	public String getAddressAlias() {
		return addressAlias;
	}
	public int getIndex() {
		return index;
	}
	private String addressAlias;
	private int index;
}
