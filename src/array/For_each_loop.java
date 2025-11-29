package array;
class Students
	{
		int rollno;
		String name;
		int marks;	
	}

	public class For_each_loop {
		public static void main(String[] args) 
		{
			Students s1=new Students();
			s1.rollno=1;
			s1.name="Navin";
			s1.marks=88;
			
			Students s2 =new Students();
			s2.rollno=2;
			s2.name="Harsh";
			s2.marks=67;
			
			Students s3=new Students();
			s3.rollno=3;
			s3.name="Kiran";
			s3.marks=97;
			
			System.out.println(s1.name + ":"+ s1.marks);
			
			Students student[]=new Students[3];
			student[0]=s1;
			student[1]=s2;
			student[2]=s3;
			System.out.print(student[0].name+student[0].marks);
			
		//	for(int i=0;i<students.length;i++)
			//{
			//	System.out.println(students[i].name+":"+students[i].marks);
			//}
			for(Students  s: student) {
				System.out.println(s.name+" : "+s.marks);
			}
			
			
//			int nums[] = new int[6];
//			nums[0]=4;
//			nums[1]=8;
//			nums[2]=3;
//			nums[3]=9;
//			
//			for(int i=0;i<nums.length;i++)
//			{
//				System.out.println(nums[i]);
//			}
		}
	}




