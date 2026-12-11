package com.gpcoder.net;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URL;
import java.net.URLConnection;

public class URLConnectionExample {
	public static void main(String[] args) {
		try {
			URL url = new URL("https://www.w3schools.com/");
			URLConnection urlConnection = url.openConnection();

			// In thêm một số thông tin header (phương thức của URLConnection trong bài viết)
			System.out.println("Content-Type : " + urlConnection.getContentType());
			System.out.println("Content-Length : " + urlConnection.getContentLength());
			System.out.println("Content-Encoding : " + urlConnection.getContentEncoding());
			System.out.println("URL : " + urlConnection.getURL());
			System.out.println("----------------------------------------");

			BufferedReader br = new BufferedReader(new InputStreamReader(urlConnection.getInputStream()));
			StringBuilder sb = new StringBuilder();
			String line;
			while ((line = br.readLine()) != null) {
				sb.append(line + "\n");
			}
			System.out.println(sb.toString());
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}
