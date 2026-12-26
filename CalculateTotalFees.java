
import java.util.List;

public class CalculateTotalFees {

	public static long totalFineCents(List<Integer> daysLate) {

		long totalFine = 0;

		if (daysLate == null || daysLate.isEmpty()) {
			return 0;
		}

		for (Integer days : daysLate) {

			if (days == null) {
				days = 0;
			}

			if (days < 0 || days > 365) {
				throw new IllegalArgumentException("Days must be between 0 and 365");
			}

			if (days <= 2) {
				totalFine += 0;
			} else if (days <= 7) {
				totalFine += (days - 2) * 50L;
			} else {
				totalFine += (5 * 50L) + ((days - 7) * 100L);
			}
		}

		return totalFine;
	}

	public static void main(String[] args) {

		
		System.out.println(totalFineCents(List.of(0,2,3,7,9)));

	}
}
