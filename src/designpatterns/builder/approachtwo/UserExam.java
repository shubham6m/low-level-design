package designpatterns.builder.approachtwo;

import java.security.InvalidParameterException;

public class UserExam {
	private int englishMarks;
	private int mathsMarks;
	private int scienceMarks;
	private String name;

	// private constructor, so that an instance cannot be created without using build method
	private UserExam() {
	}

	// to access the builder method available in builder class
	public static UserExamBuilder getBuilder(){
		return new UserExamBuilder();
	}

	public static class UserExamBuilder {
		private int englishMarks;
		private int mathsMarks;
		private int scienceMarks;
		private String name;


		public UserExamBuilder setEnglishMarks(int englishMarks) {
			this.englishMarks = englishMarks;
			return this;
		}

		public UserExamBuilder setMathsMarks(int mathsMarks) {
			this.mathsMarks = mathsMarks;
			return this;
		}

		public UserExamBuilder setScienceMarks(int scienceMarks) {
			this.scienceMarks = scienceMarks;
			return this;
		}

		public UserExamBuilder setName(String name) {
			this.name = name;
			return this;
		}

		public UserExam build() {
			// step 1 : validate the attributes
			if (englishMarks > 100 || mathsMarks > 100 || scienceMarks > 100) {
				throw new InvalidParameterException("Marks can't greater than 100");
			}
			if (englishMarks + mathsMarks > 150) {
				throw new InvalidParameterException("Sum of both cannot exceed 150.");
			}
			if (name.startsWith("0")) {
				throw new InvalidParameterException("Name cannot start with 0");
			}
			// step 2 : create parent object
			UserExam userExam = new UserExam();
			userExam.englishMarks = this.englishMarks;
			userExam.mathsMarks = this.mathsMarks;
			userExam.name = this.name;

			return userExam;
		}

	}
}
