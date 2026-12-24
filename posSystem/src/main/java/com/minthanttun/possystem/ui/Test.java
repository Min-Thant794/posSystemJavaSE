/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.minthanttun.possystem.ui;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 *
 * @author minthanttun
 */
public class Test {
    public static void main(String[] args) {
        Path path = Path.of("src/main/java/com/minthanttun/possystem/resources/images/loginImage.png");
        try {
            byte[] readFile = Files.readAllBytes(path);
            System.out.println("File" + readFile);
        } catch (IOException ex) {
            System.getLogger(Test.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }
}
