package com.sibsutis.devices;

import com.sibsutis.Printable;
import java.util.Objects;

public abstract class Device implements Printable {
    protected int id;
    protected int price;
    protected String ip;
    
    public Device(int id, int price, String ip) {
        this.id = id;
        this.price = price;
        this.ip = ip;
    }
    
    // Геттеры
    public int getId() { return id; }
    public int getPrice() { return price; }
    public String getIp() { return ip; }
    
    // Сеттеры
    public void setId(int id) { this.id = id; }
    public void setPrice(int price) { this.price = price; }
    public void setIp(String ip) { this.ip = ip; }
    
    // Абстрактный метод
    public abstract String getDeviceType();
    
    // Реализация метода из интерфейса Printable
    @Override
    public String sprint() {
        return String.format("Device{id=%d, price=%d, ip='%s', type='%s'}", 
                           id, price, ip, getDeviceType());
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Device device = (Device) o;
        return id == device.id && 
               price == device.price && 
               Objects.equals(ip, device.ip);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(id, price, ip);
    }
    
    @Override
    public String toString() {
        return sprint();
    }
}