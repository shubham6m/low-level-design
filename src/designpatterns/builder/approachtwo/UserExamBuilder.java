package designpatterns.builder.approachtwo;

import java.security.InvalidParameterException;

public class UserExamBuilder {
	private int englishMarks;
	private int mathsMarks;
	private int scienceMarks;
	private String name;

	public int getEnglishMarks() {
		return englishMarks;
	}

	public void setEnglishMarks(int englishMarks) {
		this.englishMarks = englishMarks;
	}

	public void setMathsMarks(int mathsMarks) {
		this.mathsMarks = mathsMarks;
	}

	public void setScienceMarks(int scienceMarks) {
		this.scienceMarks = scienceMarks;
	}

	public void setName(String name) {
		this.name = name;
	}

	public UserExam build() {
		// do validation
		if (englishMarks > 100 || mathsMarks > 100 || scienceMarks > 100) {
			throw new InvalidParameterException("Marks can't greater than 100");
		}
		if (englishMarks + mathsMarks > 150) {
			throw new InvalidParameterException("Sum of both cannot exceed 150.");
		}
		if (name.startsWith("0")) {
			throw new InvalidParameterException("Name cannot start with 0");
		}
		// create object
	}

}
