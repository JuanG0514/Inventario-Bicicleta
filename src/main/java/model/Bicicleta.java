package model;

public class Bicicleta {
    private Long id_bicicleta;
    private String name;
    private String type;
    private String brand;
    private String color;
    private String model;
    private Long price;
    private Long stock;


public Bicicleta( String name, String type, String brand, String color, String model, Long price, Long stock){
    
    this.name=name;
    this.type=type;
    this.brand=brand;
    this.color=color;
    this.model=model;
    this.price=price;
    this.stock=stock;
}

public Bicicleta(Long id_bicicleta, String name, String type, String brand, String color, String model, Long price, Long stock){
    this.id_bicicleta=id_bicicleta;
    this.name=name;
    this.type=type;
    this.brand=brand;
    this.color=color;
    this.model=model;
    this.price=price;
    this.stock=stock;

}

public long getId_bicicleta(){
    return id_bicicleta;
}

public void setId_Bicicleta(Long id_bicicleta){
    this.id_bicicleta=id_bicicleta;
}

public String getName(){
    return name;
}

public void setName(String name){
    this.name=name;
}

public String getType(){
    return type;
}
public void setType(String type){
    this.type=type;
}
public String getBrand(){
    return brand;
}
public void setBrand(String brand){
    this.brand=brand;
}
public String getColor(){
    return color;
}
public void setColor(String color){
    this.color=color;
}
public String getModel(){
    return model;
}
public void setModel(String model){
    this.model=model;
}
public Long getPrice(){
    return price;
}
public void setPrice(Long price){
    this.price=price;
}
public Long getStock(){
    return stock;
}
public void setStock(Long stock){
    this.stock=stock;
}
}
