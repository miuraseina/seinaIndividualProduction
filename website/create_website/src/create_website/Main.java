package create_website;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		System.out.println("神の名を入力してください：");
		Scanner sc = new Scanner(System.in);
		String input = sc.nextLine();

		if (input.length() <= 2) {
			System.out.println("メニュー名は3文字以上で入力してください");
			return;
		}



		Path path = Paths.get("resources/社員.csv");



		if (!Files.exists(path)) {
			throw new RuntimeException("CSVが見つかりません");
		}


		try (BufferedReader br = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {

			String line;


			List<String> menuList = new ArrayList<>();

			while ((line = br.readLine()) != null) {

				String[] menuWords = line.trim().split(" ");
				String[] inputWords = input.split(" ");
				boolean matched = false;

				for (String menu : menuWords) {
					for(String word : inputWords){
						if (menu.equals(word)) {
							matched = true;
							break;
						}
					}}

				if (matched) {
					menuList.add(line + ": Yes");
				} else {
					menuList.add(line + " ");
				}
			}

			for (String result : menuList) {
				System.out.println(result);
			}

		} catch (IOException e) {
			e.printStackTrace();
		}

		


	}

}
