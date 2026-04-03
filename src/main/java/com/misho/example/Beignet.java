package com.misho.example;

public class Beignet extends Pastry{

    @Override
    void accept(PastryVisitor visitor) {
        visitor.visitBeignet(this);
    }
}
