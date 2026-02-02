package org.example.ParkingSlot;

public enum ParkingSlotType {

    TWO_WHEELER {
        @Override
        public double getPriceForParking(long duration){
            return duration * 0.05;
        }
    },
    COMPACT {
        @Override
        public double getPriceForParking(long duration){
            return duration * 0.075;
        }
    },
    MEDIUM {
        @Override
        public double getPriceForParking(long duration){
            return duration * 0.09;
        }
    },
    LARGE {
        @Override
        public double getPriceForParking(long duration){
            return duration * 0.1;
        }
    };

    public abstract double getPriceForParking(long duration);
}
