
package list;


public class ListApp {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
        LinkedListInterf list = new SinglyList();
        list.addAtFront(5);
        list.deleteFirstNode();
        list.addAtFront(10);
        list.addAtFront(15);
        list.addAtRear(10);
        //list.deleteFirstNode();
        
        System.out.println("List elements are:");
        list.print();
        
	}

}
