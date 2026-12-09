package Namelist;

// The "NameList" class.
// Stores an array of names.

public class NameList
{
    // Declare variables.
    protected String[] names = new String[10];
    protected int occupied = 0;

    // Constructor.
    public NameList ()
    {
        
    } // NameList constructor


    // Add a name to end of list.
    public void insert (String name)
    {
        if (occupied == names.length){
            System.out.println("list is full!");
            
        }else{
            names[occupied] = name;
            occupied++;
        }

    } // insert method


    // Delete a name from list.
    public void delete (String name)
    {

        boolean found = false;

        for (int i = 0; i < occupied; i++) {
            if (names[i].equals(name)) {
                found = true;
                names[i] = names[occupied-1];
                occupied--;
                break;   
            }
        }

        if (found) {
            System.out.println(name + " was deleted.");
        } else {
            System.out.println(name + " was not found.");
        }
    } // delete method


    // Output list of names.
    public void printList ()
    {
        String str;

        for (int i = 0; i < occupied; i++){
            str = names[i];
            if (i < occupied - 1){
                System.out.print(str + ", ");
            }else{
                System.out.println(str);
            }
        }


    } // printList method
} /* NameList class */
