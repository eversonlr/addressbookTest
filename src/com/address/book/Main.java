
package com.address.book;

import com.address.book.dto.*;
import com.address.book.enums.*;

import java.io.*;
import java.text.*;
import java.time.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.*;
import java.util.stream.*;

public class Main {

    public static void main(String[] args) {

        List<AddressBook> dataFile = loadDataFromFile();

        //Quantity by male
        System.out.println("Total of males [ " + dataFile.stream()
                .filter(ad->ad.getGender().equals(Gender.MALE)).count() + " ]");

        //Oldest person
        System.out.println("Oldest person [ " + dataFile.stream()
                        .sorted(Comparator.comparing(AddressBook::getBirthday)).findFirst());

        //Days between
        AddressBook adBill =  dataFile.stream().filter(ad->ad.getName().contains("Bill")).findFirst().orElseGet(null);
        AddressBook adPaul =  dataFile.stream().filter(ad->ad.getName().contains("Paul")).findFirst().orElseGet(null);

        long diffMiles = Math.abs(adBill.getBirthday().getTime() - adPaul.getBirthday().getTime());
        long diffDays = TimeUnit.DAYS.convert(diffMiles, TimeUnit.MILLISECONDS);
        System.out.println("Diff Between days [ " + diffDays + " ]");
    }

    public static List<AddressBook> loadDataFromFile(){
        List<AddressBook> listData = new ArrayList<>();
        SimpleDateFormat format = new SimpleDateFormat("dd/MM/yy");

        System.out.println("Loading the data file...");

        File myObj = new File("files/AddressBook.txt");
        try (Scanner myReader = new Scanner(myObj)) {
            while (myReader.hasNextLine()) {
                String line = myReader.nextLine();
                String[] data = line.split(",");

                AddressBook addresses = new AddressBook(data[0].trim(),
                        Gender.valueOf(data[1].trim().toUpperCase(Locale.ROOT)),
                        format.parse(data[2].trim()));
                listData.add(addresses);
            }

            System.out.println("Data file loaded...");
        } catch (FileNotFoundException | ParseException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }

        return listData;
    }
}
