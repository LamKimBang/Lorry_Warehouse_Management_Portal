package com.example.demo.dtos;

public class WarehousesDTO {

	private Long id;
	private Long companyId;
	private String companyName;
	private String code;
	private String name;
	private String address;
	private Byte status;

	public WarehousesDTO() {
		super();
	}

	public WarehousesDTO(Long id, Long companyId, String companyName, String code, String name, String address,
			Byte status) {
		super();
		this.id = id;
		this.companyId = companyId;
		this.companyName = companyName;
		this.code = code;
		this.name = name;
		this.address = address;
		this.status = status;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getCompanyId() {
		return companyId;
	}

	public void setCompanyId(Long companyId) {
		this.companyId = companyId;
	}

	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public Byte getStatus() {
		return status;
	}

	public void setStatus(Byte status) {
		this.status = status;
	}

}
