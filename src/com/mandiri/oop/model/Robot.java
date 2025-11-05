package com.mandiri.oop.model;

import com.mandiri.oop.constant.Constant;

public class Robot {
    private Position position;
    private Direction direction;

    public Robot(Position position, Direction direction) {
        this.position = position;
        this.direction = direction;
    }

    public void moves(String commands){
        String[] commandArray = commands.split("");
        for (String command : commandArray) {
            move(command);
            System.out.println(this);
        }
    }

    private void move(String commandString){
        try {
            Command command = Command.valueOf(commandString);
            switch (command){
                case A : forward();
                    break;
                case R: direction = direction.turnRight();
                    break;
                case L: direction = direction.turnLeft();
            }
        } catch (Exception e) {
            System.out.println(Constant.NOT_FOUND);
        }
//        if (commandString.equals("A")){
//            forward();
//        }
//
//        if (commandString.equals("R")){
////            switch (direction){
////                case EAST :
////                    direction = Direction.SOUTH;
////                    break;
////                case NORTH:
////                    direction = Direction.EAST;
////                    break;
////                case WEST:
////                    direction = Direction.NORTH;
////                    break;
////                case SOUTH:
////                    direction = Direction.WEST;
////                    break;
////            }
//            direction  = direction.turnRight();
//        }
//
//        if (commandString.equals("L")){
////            switch (direction){
////                case EAST :
////                    direction = Direction.NORTH;
////                    break;
////                case NORTH:
////                    direction = Direction.WEST;
////                    break;
////                case WEST:
////                    direction = Direction.SOUTH;
////                    break;
////                case SOUTH:
////                    direction = Direction.EAST;
////                    break;
////            }
//            direction = direction.turnLeft();
//        }
    }

    private void forward() {
        if (this.direction == Direction.EAST) {
            position = position.getRight();
        }
        if (this.direction == Direction.NORTH) {
            position = position.getTop();
        }
        if (this.direction == Direction.SOUTH) {
            position = position.getBottom();
        }
        if (this.direction == Direction.WEST) {
            position = position.getLeft();
        }
    }

    @Override
    public String toString() {
        return "Robot{" +
                "position=" + position +
                ", direction=" + direction +
                '}';
    }
}
