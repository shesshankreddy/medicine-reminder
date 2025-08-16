import model.User;
import model.Medicine;
import utils.ReminderService;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ReminderService reminderService = new ReminderService();
        reminderService.start();
    }
}