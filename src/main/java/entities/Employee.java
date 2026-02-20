package entities;

import java.util.Objects;

public class Employee {


    private String name;
    private Integer hoursWorked;
    private Double hourValue;


    public Employee() {

    }

    public Employee(String name, Integer hoursWorked, Double hourValue) {

        this.name = name;
        this.hoursWorked = hoursWorked;
        this.hourValue = hourValue;

    }

    public Integer gethoursWorked() {
        return hoursWorked;
    }

    public void sethoursWorked(Integer hoursWorked) {
        this.hoursWorked = hoursWorked;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double gethourValue() {
        return hourValue;
    }

    public void sethourValue(Double hourValue) {
        this.hourValue = hourValue;
    }

    public Double Payment() {
        return hourValue * hoursWorked;

    }

    public String toString(){
        return
                String.format(
                        "Name: %s\nHours: %d\nValue/hour: %.2f\nPayment: %.2f",
                        getName(),
                        gethoursWorked(),
                        gethourValue(),
                        Payment()
                );

    }


}
