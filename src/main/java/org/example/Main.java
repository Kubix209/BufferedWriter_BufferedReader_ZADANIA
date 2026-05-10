package org.example;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println();
        System.out.println("ZADANIE 1");
        System.out.println();

        BufferedReader reader = new BufferedReader(new FileReader("notes.txt"));

        int lineCounter = 0;
        int wordCounter = 0;
        int charCounter = 0;

        String line = reader.readLine();

        while (line != null) {
            lineCounter++;
            charCounter += line.length();
            if (!line.trim().isEmpty()) {
                String[] words = line.trim().split("\\s+");
                wordCounter += words.length;
            }
            line = reader.readLine();
        }

        System.out.println("Ilość linii : " + lineCounter);
        System.out.println("Ilość słów : " + wordCounter);
        System.out.println("Ilość znaków : " + charCounter);
        reader.close();

        System.out.println();
        System.out.println("ZADANIE 2");
        System.out.println();

        String[] losowaNotatka = {"dziś", "trenuję", "reader", "oraz", "writer"};

        BufferedWriter piszeLosowaNotatka = new BufferedWriter(new FileWriter("source.txt"));

        for (String slowo : losowaNotatka) {
            piszeLosowaNotatka.write(slowo);
            piszeLosowaNotatka.newLine();
        }
        piszeLosowaNotatka.close();

        BufferedReader czytamSource = new BufferedReader(new FileReader("source.txt"));
        BufferedWriter kopiujeSource = new BufferedWriter(new FileWriter("copied.txt"));

        line = czytamSource.readLine();

        while (line != null) {
            kopiujeSource.write(line);
            kopiujeSource.newLine();
            line = czytamSource.readLine();
        }

        kopiujeSource.write("Ten plik został skopiowany");
        czytamSource.close();
        kopiujeSource.close();

        System.out.println();
        System.out.println("ZADANIE 3");
        System.out.println();

        Scanner input = new Scanner(System.in);
        BufferedWriter zapisujeNotatki = new BufferedWriter(new FileWriter("logs.txt", true));
        String notatka;

        while (true) {
            System.out.println("Wpisz swoją notatkę, jeśli chcesz wyjść wpisz exit");
            notatka = input.nextLine();
            if (notatka.equals("exit")) {
                break;
            } else {
                zapisujeNotatki.write(notatka);
                zapisujeNotatki.newLine();
            }
        }

        zapisujeNotatki.close();

        System.out.println();
        System.out.println("ZADANIE 4");
        System.out.println();

        String[] osoby = {"Jakub 27", "Kuba 15", "Jan 18", "Jakubek 19"};

        BufferedWriter dziennik = new BufferedWriter(new FileWriter("users.txt"));

        for (String osoba : osoby) {
            dziennik.write(osoba);
            dziennik.newLine();
        }

        dziennik.close();

        BufferedReader czytnikOsob = new BufferedReader(new FileReader("users.txt"));
        BufferedWriter dzienikPelnoletnich = new BufferedWriter(new FileWriter("adults.txt"));

        line = czytnikOsob.readLine();

        while (line != null) {
            String[] parts;
            parts = line.split(" ");
            int age = Integer.parseInt(parts[1]);
            if (age >= 18) {
                dzienikPelnoletnich.write(line);
                dzienikPelnoletnich.newLine();
            }
            line = czytnikOsob.readLine();
        }

        dzienikPelnoletnich.close();
        czytnikOsob.close();

        System.out.println();
        System.out.println("ZADANIE 5");
        System.out.println();

        int[] numbers = {5, 10, 15, 20};

        BufferedWriter piszeLiczby = new BufferedWriter(new FileWriter("numbers.txt"));

        for (int number : numbers) {
            String zmianaFormatu = String.valueOf(number);
            piszeLiczby.write(zmianaFormatu);
            piszeLiczby.newLine();
        }

        piszeLiczby.close();

        BufferedReader czytnikLiczb = new BufferedReader(new FileReader("numbers.txt"));
        BufferedWriter dzialaniaLiczb = new BufferedWriter(new FileWriter("report.txt"));

        line = czytnikLiczb.readLine();
        int number = Integer.parseInt(line);

        int suma = number;
        int licznik = 1;
        double srednia;
        int max = number;
        int min = number;

        line = czytnikLiczb.readLine();

        while (line != null) {
            number = Integer.parseInt(line);
            suma += number;
            licznik++;
            if (number > max) {
                max = number;
            }
            if (number < min) {
                min = number;
            }
            line = czytnikLiczb.readLine();
        }

        srednia = (double) suma / licznik;

        dzialaniaLiczb.write("Suma : " + suma);
        dzialaniaLiczb.newLine();
        dzialaniaLiczb.write("Średnia : " + srednia);
        dzialaniaLiczb.newLine();
        dzialaniaLiczb.write("Maksymalna : " + max);
        dzialaniaLiczb.newLine();
        dzialaniaLiczb.write("Minimalna : " + min);

        czytnikLiczb.close();
        dzialaniaLiczb.close();


    }
}