package utils;

import model.Medicine;
import model.User;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

public class ReminderService {
    private List<User> users = new ArrayList<>();

    public void start() {
        User user = new User("SHESSHANK REDDY", 60);
        user.addMedicine(new Medicine("DOLO 650", 10, LocalTime.now().plusSeconds(10)));

        users.add(user);

        Timer timer = new Timer();
        timer.schedule(new TimerTask() {
            @Override
            public void run() {
                checkReminders();
            }
        }, 0, 10000); // Check every 10 seconds
    }

    private void checkReminders() {
        LocalTime now = LocalTime.now().withSecond(0).withNano(0);
        for (User user : users) {
            for (Medicine med : user.getMedicines()) {
                if (med.getTime().withSecond(0).withNano(0).equals(now)) {
                    System.out.println("Reminder for " + user.getName() + ": Take " + med.getName());
                    med.takeDose();
                }
            }
        }
    }
}