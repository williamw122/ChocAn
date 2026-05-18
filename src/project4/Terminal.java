// author: Jake Bennett
package project4;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
@SuppressWarnings("unused")

public class Terminal {
	
	public boolean requestCheck() {
		System.out.println("Enter service code.");
		Terminal t = new Terminal();
		int code = 0;
		code = t.readInt();
		VerificationController v = new VerificationController();
		return VerificationController.check(code);
	}
	public String readString() {
		InputStreamReader sr = new InputStreamReader(System.in);
		BufferedReader br = new BufferedReader(sr);
		try {
			String input = br.readLine();
			return input;
		} catch (IOException e) {
			e.printStackTrace();
			return null;
		}
	}
	
	public Integer readInt() {
		InputStreamReader sr = new InputStreamReader(System.in);
		BufferedReader br = new BufferedReader(sr);
		try {
			String input = br.readLine();
			Integer num = Integer.parseInt(input);
			return num;
		} catch (IOException e) {
			e.printStackTrace();
			return -1;
		}
	}
}
