package com.nous.ventas_nous.model.dto.suppliers;

public class SupplierResponseDto {
    private Long id;
    private String name;
    private String comName;
    private String alias;
    private String phone;
    private String cuil;

    public SupplierResponseDto() {}

    public SupplierResponseDto(Long id, String name, String comName, String alias, String phone, String cuil) {
        this.id = id;
        this.name = name;
        this.comName = comName;
        this.alias = alias;
        this.phone = phone;
        this.cuil = cuil;
    }

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getComName() { return comName; }
    public void setComName(String comName) { this.comName = comName; }

    public String getAlias() { return alias; }
    public void setAlias(String alias) { this.alias = alias; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getCuil() { return cuil; }
    public void setCuil(String cuil) { this.cuil = cuil; }
}
