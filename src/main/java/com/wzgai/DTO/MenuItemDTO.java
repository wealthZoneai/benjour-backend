package com.wzgai.DTO;
 
public class MenuItemDTO {
    private Long id;
    private String name;
    private Double price;
    private String imageUrl;
 
    // Constructors
    public MenuItemDTO() {}
    public MenuItemDTO(Long id, String name, Double price, String imageUrl) {
		super();
		this.id = id;
		this.name = name;
		this.price = price;
		this.imageUrl = imageUrl;
	}
	public MenuItemDTO(Long id, String name) {
        this.id = id;
        this.name = name;
    }
 
    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
	public Double getPrice() {
		return price;
	}
	public void setPrice(Double price) {
		this.price = price;
	}
	public String getImageUrl() {
		return imageUrl;
	}
	public void setImageUrl(String imageUrl) {
		this.imageUrl = imageUrl;
	}
    
}
 
 