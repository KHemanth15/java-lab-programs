import java.util.*;
class ListString
{
	public static void main(String args[])
	{
		ArrayList<String> li= new ArrayList<>();

		li.add("teja");
		li.add("lucky");
		li.add("uday");
		System.out.println(li);
		System.out.println("Added elements into Created Lists: " +li);
		//read
		System.out.println("Get Specified element from list:" +li.get(2));
		
		//update
		li.set(0,"C++");
		System.out.println("Updates List: " +li);
		
		//Delete
		li.remove(1):
		System.out.println("After Deletion: " +li);
	}
}