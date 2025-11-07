package com.example.flyingsquirrel.behavior;

public class NoFlyBehavior implements FlyBehavior {
    @Override
    public void fly() {
        System.out.println("날 수 없어요!");
    }
}
