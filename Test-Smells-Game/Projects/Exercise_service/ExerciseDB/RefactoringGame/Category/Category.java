package com.dariotintore.tesi;

import java.util.Objects; 

public class Category {

    private String name;

    public Category() {
    }

    public Category(String name) {
        this.name = name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;                     // stesso riferimento
        if (obj == null || getClass() != obj.getClass())  // tipo o null diversi
            return false;

        Category other = (Category) obj;
        return Objects.equals(this.name, other.name);     // confronto sicuro
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }

    @Override
    public String toString() {
        return "Category{name='" + name + "'}";
    }
}
