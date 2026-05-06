package com.google.appinventor.components.runtime.util;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

/* JADX INFO: loaded from: classes.dex */
public class UrlData {
    public String getUrlData(String urlString) {
        try {
            URL url = new URL(urlString);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");
            String response = "";
            StringBuilder sb = new StringBuilder();
            BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream(), "UTF-8"));
            while (true) {
                String line = br.readLine();
                if (line != null) {
                    sb.append(line);
                    response = sb.toString();
                } else {
                    br.close();
                    return response;
                }
            }
        } catch (IOException e) {
            return "ERROR:" + e.getMessage();
        }
    }
}
