package me.comradam.adamssupplyanddemand1_5.util;

import me.comradam.adamssupplyanddemand1_5.AdamsSupplyAndDemand;

import java.io.*;

public class readAndWrite {
    public static void read() {
        try {
            FileReader fr = new FileReader("SupplyAndDemand.txt");
            BufferedReader br = new BufferedReader(fr);

            String str;
            String str2;
            String str3;
            String str4;

            int n = 0;
            double m = 0;
            double x = 0;

            while ((str = br.readLine()) != null) {
                if ((str2 = br.readLine()) != null) {
                    n = Integer.parseInt(str2);
                }
                if ((str3 = br.readLine()) != null) {
                    m = Double.parseDouble(str3);
                }
                if ((str4 = br.readLine()) != null) {
                    x = Double.parseDouble(str4);
                }
                if (ItemStatsList.getItemStats(str) != null) {
                    ItemStatsList.getItemStats(str).setCount(n);
                    ItemStatsList.getItemStats(str).setIntercept(m);
                    ItemStatsList.getItemStats(str).setPrice(x);
                }
            }

            br.close();
        } catch (IOException e) {
            AdamsSupplyAndDemand.LOGGER.info("Trouble reading file SupplyAndDemand.txt");
        }

    }

    public static void write() {
        try {
            FileWriter fw = new FileWriter("SupplyAndDemand.txt");
            BufferedWriter bw = new BufferedWriter(fw);

            for (ItemStats is : ItemStatsList.list) {
                bw.write(is.getItem().toString() + "\n");
                bw.write(is.getCount() + "\n");
                bw.write(is.getIntercept() + "\n");
                bw.write(is.getPrice() + "\n");
            }

            bw.close();
        } catch (IOException e) {
            AdamsSupplyAndDemand.LOGGER.info("Trouble writing file SupplyAndDemand.txt");
        }
    }
}
