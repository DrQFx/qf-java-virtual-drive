package qf.drqf.Log;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.Date;

public class Log {
    String action;
    String text;
    Date time = new Date();
    File file = new File("log.log");

    public Log(Integer code) {
        switch (code) {
            case 50:
                this.action = "50 INFO";
                this.text = "DRIVE CONNECTED";
                break;
            case 51:
                this.action = "51 INFO";
                this.text = "DATA WRITTEN";
                break;
            case 52:
                this.action = "52 INFO";
                this.text = "COMMAND ACCEPTED";
                break;
            case 53:
                this.action = "53 INFO";
                this.text = "CHECKING THE DRIVE";
                break;
            case 101:
                this.action = "101 WARN!";
                this.text = "DATA WILL BE OVERWRITTEN!";
                break;
            case 201:
                this.action = "201 ERR!";
                this.text = "FILE NOT FOUND!";
                break;
            case 202:
                this.action = "202 ERR!";
                this.text = "DATA IS NOT VALID";
                break;
            case 203:
                this.action = "203 ERR!";
                this.text = "UNABLE TO LOAD DISK";
                break;
            case 700:
                this.action = "700 INFO";
                this.text = "COMPLETED | OKAY";
                break;
            default:
                this.action = "00 ERR!";
                this.text = "UNKNOWN ERROR!";
                break;
        }
    }

    public void write(Log log) {
        Path path = Paths.get(this.file.toURI());
        String output = toString(log) + "\n";

        try {
            Files.write(path, output.getBytes(StandardCharsets.UTF_8), StandardOpenOption.APPEND);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public String toString(Log log) {
        return "[ " + action + " ] [ " + time + " ] " + text;
    }
}
