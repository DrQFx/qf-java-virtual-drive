package qf.drqf;

import qf.drqf.Driver.Driver;
import qf.drqf.Log.Log;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException {
        Driver driver = new Driver();

        driver.formatize(new File(args[0]), 128000);
        Log log = new Log(driver.checkDisk(new File(args[0])));

        log.write(log);
    }
}