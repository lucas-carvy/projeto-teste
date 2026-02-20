package entities;

public class outsourcedEmployee extends Employee {

    private Double additionalCharge;

    public outsourcedEmployee(String name, Integer hoursWorked, Double hourValue, Double additionalCharge) {
        super(name, hoursWorked, hourValue);
        this.additionalCharge = additionalCharge;

    }

    public Double getAdditionalCharge() {
        return additionalCharge;
    }

    @Override
    public Double Payment() {
        return gethourValue() * gethoursWorked() + additionalCharge;

    }


    public String toString(){
        return
                String.format(
                        "Name: %s%n" +
                                "Hours Worked: %d%n" +
                                "Hour Value: %.2f%n" +
                                "Additional Charge: %.2f%n" +
                                "Payment: %.2f",
                        getName(),
                        gethoursWorked(),
                        gethourValue(),
                        getAdditionalCharge(),
                        Payment()
                );
    }

}
