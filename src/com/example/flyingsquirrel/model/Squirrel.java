package com.example.flyingsquirrel.model;

import com.example.flyingsquirrel.behavior.FlyBehavior;

public abstract class Squirrel {
    private FlyBehavior flyBehavior;

    public Squirrel(FlyBehavior flyBehavior) {
        this.flyBehavior = flyBehavior;
    }

    // 공통의 행동
    public void eat() {
        System.out.println("🌰 도토리를 먹습니다.");
    }
    public void run() {
        System.out.println("🐿️ 나무 위를 재빠르게 뛰어다닙니다.");
    }
    public void jump() {
        System.out.println("🐿️ 다른 나무를 향해 점프합니다.");
    }

    // 바뀌는 행동, 실제 행동은 각 객체에 위임하는 방법
    public void performFly() {
        flyBehavior.fly();
    }
    
    /**
     * 실행 중 다람쥐의 나는 행동(FlyBehavior) 동적으로 변경하는 Setter
     */
    public void setFlyBehavior(FlyBehavior flyBehavior) {
        this.flyBehavior = flyBehavior;
        System.out.println("==== 새로운 날기 행동이 설정 됨! ====");
    }
}