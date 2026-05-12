package create_website;

import java.util.SplittableRandom;

public class ProbabilityBranch {
	private static final SplittableRandom random = new SplittableRandom();

	public static void random(String[] args) {
		runWithProbability(
				() -> System.out.println("ヒバナーのみんな～！"),  
				() -> System.out.println("こん火花～！"),  
				20
				);
	}



	public static void runWithProbability(Runnable positiveCase, Runnable negativeCase, int percent) {
		if (random.nextInt(1, 101) <= percent) {
			positiveCase.run();
		} else {
			negativeCase.run();
		}
	}


}
