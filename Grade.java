public class Grade
{
	double weight;
	int grade;
	String assignment;

	public Grade()
	{
		weight = 1.0;
		grade = 0;
		assignment = "";
	}

	public Grade(double weight, int grade, String assignment)
	{
		this.weight = weight;
		this.grade = grade;
		this.assignment = assignment;
	}
	public void getWeight()
	{
		System.out.println(weight);
	}
	public static void main(String[] args)
	{
		Grade grade = new Grade(0.32, 90, "Test");
		grade.getWeight();
	}

}

