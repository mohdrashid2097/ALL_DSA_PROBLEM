package compositionAndAggregation;

class Room{
	
	void display() {
		System.out.println("Room Exist");
	}
}
public class CompositionHouseDemo {
	
	private Room room;
	CompositionHouseDemo(){
		room = new Room(); // created inside house
	}
	
	void showHouse() {
		room.display();
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		CompositionHouseDemo h = new CompositionHouseDemo();
		h.showHouse();
		
		//1. Composition (Strong HAS-A relationship)
		//A house contains rooms. If the house is destroyed, its rooms (as parts of that house) also cease to exist.

	}

}
