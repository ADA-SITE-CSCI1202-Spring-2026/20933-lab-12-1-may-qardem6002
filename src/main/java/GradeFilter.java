import java.util.HashMap;

@FunctionalInterface
interface GradeRule {
	boolean test(int grade);
}

public class GradeFilter {
	public static void main(String[] args) {
		HashMap<String, Integer> grades = new HashMap<>();
		grades.put("Ali", 85);
		grades.put("Leyla", 92);
		grades.put("Murad", 55);
		grades.put("Nigar", 70);
		grades.put("Kamran", 40);
		// ===== TODO 1 =====
		// Create passedRule lambda.
		GradeRule passedRule = grade -> grade >= 50;
		// ===== TODO 2 =====
		// Create excellentRule lambda.
		GradeRule excellentRule = grade -> grade >= 85;
		System.out.println("Passed students:");
		// ===== TODO 3 =====
		// Print passed students.
		grades.forEach((k, v) -> {
			if (passedRule.test(v)) {
				System.out.println(k + " passed with :" + v + " points");
			}
		});
		System.out.println("\nExcellent students:");
		// ===== TODO 4 =====
		// Print excellent students.

		grades.forEach((k, v) -> {
			if (excellentRule.test(v)) {
				System.out.println(k + " passed excellently with : " + v + " points");
			}
		});
	}
}