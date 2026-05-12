package create_website;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {

		System.out.println("火花に関するキーワードをいれてね＾＾：");
		Scanner sc = new Scanner(System.in);
		String keyword = sc.nextLine();

		sc.close();


		if (keyword.length() <= 2) {
			System.out.println("かんじよめないのかな(＾＾)");
			return;
		}



		Path hibana = Paths.get("resources/hibana.csv");
		Path message = Paths.get("resources/message.csv");



		if (!Files.exists(hibana)||!Files.exists(message)) {
			throw new RuntimeException("CSVが見つかりません");
		}

		String foundId = null;


		try (BufferedReader br = Files.newBufferedReader(hibana, StandardCharsets.UTF_8)) {

			String line;

			while ((line = br.readLine()) != null) {

				if (line.isEmpty()) continue;

				String[] cols = line.split(",");
				if (cols.length < 2) continue;

				String id = cols[0];
				String messages = cols[1];

				if (messages.equals(keyword)) {
					foundId = id;
					break;
				}

			}
			br.close();

		} catch (IOException e) {
			e.printStackTrace();
		}

		if (foundId == null) {
			System.out.println("ルールは～破るためにある～");
			return;
		}
		try (BufferedReader brs = Files.newBufferedReader(message, StandardCharsets.UTF_8)) {

			String lines;

			while ((lines = brs.readLine()) != null) {
				String[] data = lines.split(",");
				if (data[0].equals(foundId)) {
					System.out.println("火花ちゃんからのメッセージ：　" + data[1]);
					break;
				}
			}

			brs.close();

		} catch (IOException e) {
			e.printStackTrace();
		}

	}


}



