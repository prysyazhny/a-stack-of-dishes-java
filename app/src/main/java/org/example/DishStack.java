package org.example;

public class DishStack {
    private Dish[] dishes;
    private int top;
    private static final int INITIAL_CAPACITY = 10;

    public DishStack() {
        dishes = new Dish[INITIAL_CAPACITY];
        top = -1;
    }

    public void push(Dish dish) {
        if (top == dishes.length - 1) {
            resize();
        }
        dishes[++top] = dish;
    }

    public Dish pop() {
        if (isEmpty()) {
            return null; 
        }
        Dish dish = dishes[top];
        dishes[top--] = null;
        return dish;
    }

    public Dish peek() {
        if (isEmpty()) {
            return null;
        }
        return dishes[top];
    }

    public int size() {
        return top + 1;
    }

    public boolean isEmpty() {
        return top == -1;
    }

    private void resize() {
        int newSize = dishes.length * 2;
        Dish[] newDishes = new Dish[newSize];
        System.arraycopy(dishes, 0, newDishes, 0, dishes.length);
        dishes = newDishes;
    }
}
