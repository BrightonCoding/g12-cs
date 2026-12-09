package Namelist;

// A class that keeps list sorted called SortedList.

public class SortedList extends NameList
{
    // Constructor for SortedList.
    public SortedList ()
    {
	super ();      // Call NameList ' s constructor.
    } // SortedList constructor

    // Override insert method of NameList.
    public void insert (String name)
    {
	if (occupied >= names.length){
        System.out.println("invalid");
        return;
    }

    int low = 0;
    int high = occupied;


	// Find the index where the name should go.
	while(low < high){
        int mid = (low+high)/2;
        int compare = names[mid].compareTo(name);

        if (compare == 0){
            low = mid;
            break;
        } else if (compare < 0){
            low = mid + 1;
        }else {
            high = mid;
        }
    }

	// Shift the remaining items to make room.
        for (int i = occupied; i > low; i--){
            names[i] = names[i-1];
            
        }
	// Insert the new item in the proper location.
    names[low] = name;
    occupied++;
    
    } // insert method


    // Override delete method of NameList.
    public void delete (String name)
    {
	// Find the location of the delete.
	int low = 0;
    int high = occupied;


	// Find the index where the name should go.
	while(low < high){
        int mid = (low+high)/2;
        int compare = names[mid].compareTo(name);

        if (compare == 0){
            low = mid;
            break;
        } else if (compare < 0){
            low = mid + 1;
        }else {
            high = mid;
        }
    }

        if (low < occupied && names[low].equals(name))
        {
            // Shift remaining items down.
            for (int i = low; i < occupied - 1; i++)
                names[i] = names[i + 1];
            occupied--;
            names[occupied] = null;
            System.out.println(name + " was deleted.");
        }
        else
        {
            System.out.println(name + " was not found.");
        }
    }
    } // delete method /* SortedList class */
