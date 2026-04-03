package com.misho.example;

abstract class Pastry {
    abstract void accept(PastryVisitor visitor);
}
