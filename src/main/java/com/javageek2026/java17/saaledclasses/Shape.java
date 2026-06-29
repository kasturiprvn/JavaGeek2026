package com.javageek2026.java17.saaledclasses;

public sealed interface Shape permits Circle, Square, Rectangle {
    double area();
}
