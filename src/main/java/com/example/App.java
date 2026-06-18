package com.example;

import com.google.common.collect.ImmutableList;
import org.apache.commons.io.FileUtils;
import java.io.File;
import java.io.IOException;

public class App {
    public static void main(String[] args) throws IOException {
        System.out.println(ImmutableList.of("Apple", "Banana", "Cherry"));
        FileUtils.copyFile(new File("source.txt"), new File("destination.txt"));
        System.out.println("File copied successfully!");
    }
}
