package com.modernjava.sealed;

//sealed only allows the permits classes to inherit from Car

public sealed class Car extends Vehicle implements SmartMediaPlayer permits FlyingCar{
    @Override
    public String drive() {
        return "CAR";
    }


    @Override
    public void connectPhone() {
        System.out.println("Phone Connected");
    }
}
