package com.misho.example;

public class Cruller extends Pastry{

    @Override
    void accept(PastryVisitor visitor) {
        visitor.visitCruller(this);
    }
}
