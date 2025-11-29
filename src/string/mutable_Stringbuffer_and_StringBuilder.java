package string;

public class mutable_Stringbuffer_and_StringBuilder {
public static void main(String[] args) {
	StringBuffer sb=new StringBuffer("Navin12345678");
	StringBuffer sn=new StringBuffer("Navin");
	 System.out.println(sb.capacity()+" bytes");
	 System.out.println(sb.length());
	// System.out.println(sb.append("bsjd"));
	 System.out.println(sb.compareTo(sn));//compare capacity as compare to sb
	 System.out.println(sb.charAt(2));//give value at index
	 System.out.println(sb.substring(2, 9));
	// System.out.println(sb.reverse());
	// String str=sb;//give error as type mis match to resolve do below step
	   String str=sb.toString();
	   System.out.println(str);
	   //System.out.println(sb.deleteCharAt(0));
	   System.out.println(sb.insert(0, "hello "));
	   System.out.println(sb.insert(0, sn+" ")); //insert other object value in first object value
}
}

