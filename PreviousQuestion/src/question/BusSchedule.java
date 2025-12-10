package question;

import java.util.Stack;

public class BusSchedule {
    public static void main(String[] args) {
        Stack<String> busSchedule = new Stack<String>();
        busSchedule.push("Bus 1");
        busSchedule.push("Bus 2");
        busSchedule.push("Bus 3");
        busSchedule.push("Bus 4");
        busSchedule.push("Bus 5");

        System.out.println("Bus Schedule:");
        while (!busSchedule.empty()) {
            System.out.println(busSchedule.pop());
        }
    }
}