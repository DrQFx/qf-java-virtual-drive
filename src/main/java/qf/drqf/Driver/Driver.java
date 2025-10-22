package qf.drqf.Driver;

import qf.drqf.Log.Log;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Driver {
    Log log = new Log(00);

    Block chunkBegin = new Block(1, 1, 1, 1, 1);
    Block chunkEnd = new Block(1, 0, 0, 1, 2);

    public Log initializeDrive(File file) throws FileNotFoundException {
        this.log = new Log(checkDisk(file));
        log.write(log);
        return log;
    }

    public Integer checkDisk(File file) throws FileNotFoundException {
        Scanner scanner = new Scanner(file);
        List<Integer> bytes = new ArrayList<>();
        List<Block> output = new ArrayList<>();

        while (scanner.hasNext()) {
            Block block = new Block(scanner.nextInt(), scanner.nextInt(), scanner.nextInt(), scanner.nextInt(), 0);
            output.add(block);
        }

        output.forEach(System.out::println);

        if (!isValid(output)) {
            return 203;
        }
        if (output.size()%4==0 && output.size()<=1024) {
            return 203;
        }
        return 50;
    }

    public void formatize(File file, int size) {
        Block initBlock0 = new Block(1, 0, 0, 0, 1);
        Block initBlock1 = new Block(0, 0, 0, 1, 2);

        String value = "0 ";

        if (size % 4 != 0) {
            Log log = new Log(202);
            log.write(log);
        }

        try (RandomAccessFile raf = new RandomAccessFile(file, "rw")) {
            for (int i = 0; i <= size; i++) {
                raf.write(value.getBytes());
            }
            writeBlock(file, initBlock0);
            writeBlock(file, initBlock1);
            log = new Log(51);
        } catch (IOException e) {
            log = new Log(201);
            log.write(log);
            e.printStackTrace();
        }
        log.write(log);
    }

    public Boolean isValid(List<Block> blocks) {
        Block initBlock0 = new Block(1, 0, 0, 0, 1);
        Block initBlock1 = new Block(0, 0, 0, 1, 2);

        if (blocks.get(0) != initBlock0) {
            return false;
        }
        if (blocks.get(1) != initBlock1) {
            return false;
        }
        return true;
    }

    public List<Integer> readFile(File file) throws FileNotFoundException {
        Scanner scanner = new Scanner(file);
        List<Integer> output = new ArrayList<>();
        log = new Log(50);

        int pos = 0;
        int i = 0;

        while (scanner.hasNext()) {
            i = scanner.nextByte();

            pos++;
            output.add(i);
        }

        log.write(log);
        return output;
    }

    public void writeToFile(File file, String value) throws IOException {
        Path path = Paths.get(file.toURI());
        String finalValue = value + " ";


        try {
            Files.write(path, finalValue.getBytes(StandardCharsets.UTF_8), StandardOpenOption.APPEND);
            log = new Log(51);
        } catch (IOException e) {
            log = new Log(201);
            log.write(log);
            e.printStackTrace();
        }
        log.write(log);
    }

    public void writeBlock (File file, Block block) throws IOException {
        Path path = Paths.get(file.toURI());
        Integer index = block.getIndex();
        String value1 = block.getByte1() + " ";
        String value2 = block.getByte2() + " ";
        String value3 = block.getByte3() + " ";
        String value4 = block.getByte4() + " ";

        RandomAccessFile raf = new RandomAccessFile(file, "rw");

        if (index != 0) {
            try {
                raf.seek(index);
                raf.write(value1.getBytes());
                raf.write(value2.getBytes());
                raf.write(value3.getBytes());
                raf.write(value4.getBytes());

                log = new Log(51);
            } catch (IOException e) {
                log = new Log(201);
                log.write(log);
                e.printStackTrace();
            }
            log.write(log);
        }

        try {
            raf.write(value1.getBytes());
            raf.write(value2.getBytes());
            raf.write(value3.getBytes());
            raf.write(value4.getBytes());

            log = new Log(51);
        } catch (IOException e) {
            log = new Log(201);
            log.write(log);
            e.printStackTrace();
        }
        log.write(log);
    }
}
