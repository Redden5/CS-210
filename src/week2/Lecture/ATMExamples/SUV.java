package week2.Lecture.ATMExamples;

import week2.Lecture.ATMExamples.Car;

public class SUV extends Car {

    public SUV(String make, String model, int year) {
        super(make, model, year);
    }
    @Override
    public void setMake(String make) {
         super.setMake(make + " SUV");
     }

}
