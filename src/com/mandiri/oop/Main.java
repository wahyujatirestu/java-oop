package com.mandiri.oop;

import com.mandiri.oop.model.Direction;
import com.mandiri.oop.model.Position;
import com.mandiri.oop.model.Robot;

public class Main {
    public static void main(String[] args) {
        Position position = new Position(2,3);
        Direction direction = Direction.EAST;
        Robot robot = new Robot(position, direction);

        robot.moves("AARAAAA");
    }
}