import java.util.*;
class NameComparater implements Comparator<Studentinfo>
{
	public int compare(Studentsinfo s1, Studentinfo s2)
	{
		return s1.name.compareTo(s2.name)
	}
}
