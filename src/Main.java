/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import pbo_2310010187.crud;
import Form.FormLogin;
/**
 *
 * @author ZAINI
 */
public class Main {
    public static void main(String[] args) {
        crud.connect(); // sambungkan database
        new FormLogin().setVisible(true);
    }
}
