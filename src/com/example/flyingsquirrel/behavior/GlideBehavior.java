package com.example.flyingsquirrel.behavior;

public class GlideBehavior implements FlyBehavior {
    @Override
    public void fly() {
        System.out.println("🪽 날개막을 펴고 멋지게 활공합니다!");
    }
}
