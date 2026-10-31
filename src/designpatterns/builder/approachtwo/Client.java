package designpatterns.builder.approachtwo;

public class Client {
	public static void main(String[] args) {

		UserExam userExam;
		try {
//			// set the parameters
//			UserExam.UserExamBuilder userExamBuilder = userExam.getBuilder();
//			userExamBuilder.setName("shubham");
//			userExamBuilder.setEnglishMarks(80);
//			userExamBuilder.setMathsMarks(50);
//			// call the build method
//			userExam = UserExam.getBuilder().build();
			
			
			userExam = UserExam.getBuilder()
								.setEnglishMarks(10)
								.setMathsMarks(20)
								.setName("Shubham")
								.build();
					
		} catch (Exception e) {
			System.out.println("some parameter(s) value are wrong");
		}
	}
}
