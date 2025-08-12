package com.modernjava.sealed;

//public final class Truck extends Vehicle{
//}

//non-sealed allow other classes to inherit from Truck

public non-sealed class Truck extends Vehicle{
    @Override
    public String drive() {
        return "TRUCK";
    }

}
