package api.hitachi.drone.service.impl;

import api.hitachi.drone.service.Shape;
import org.springframework.stereotype.Service;


public class Circle implements Shape {
    private double radius;

    // constructor, getters, and setters


    public Circle(double radius) {
        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    @Override
    public double getArea() {
        return Math.PI * 4 * 5;
    }
}
