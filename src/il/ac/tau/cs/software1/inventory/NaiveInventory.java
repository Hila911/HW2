package il.ac.tau.cs.software1.inventory;

/*
 * A simple array-based Inventory (Question 6).
 */
public class NaiveInventory implements Inventory {

	private static final int INITIAL_CAPACITY = 100;

	// TODO: add the fields:
	//       - an array of Collectibles (it may be larger than the number of items actually stored)
	//       - an int that counts how many items are actually stored

	private Collectible[] coll_arr = new Collectible[INITIAL_CAPACITY];
	private int counter = 0;
	private int current_capacity = INITIAL_CAPACITY;

	public NaiveInventory() {
		// TODO: implement
	}

	@Override
	public void collect(Collectible collectible) {
		// TODO: implement
		if (counter < current_capacity){
			coll_arr[counter] = collectible;
			counter++;
		}
		else{
			Collectible[] coll_arr_new = new Collectible[current_capacity*2];
			for (int i=0;i<current_capacity;i++){
				coll_arr_new[i] = coll_arr[i];
			}
			current_capacity = current_capacity*2;
			coll_arr = coll_arr_new;
			coll_arr[counter] = collectible;
			counter++;
		}
	}

	@Override
	public float getTotalWeight() {
		// TODO: implement
		float sum = 0;
		for (int i = 0; i < counter; i++){
			sum += coll_arr[i].getWeight();
		}
		return sum;
	}

	@Override
	public int getCurrentCount() {
		// TODO: implement
		return counter;
	}

	// Returns the array of Collectibles that is stored in the field of this class
	public Collectible[] getCollArr() {
		// TODO: implement
		return coll_arr;
	}
	// public static void main(){
	// 	NaiveInventory x = new NaiveInventory();
	// 	System.out.println(x.getTotalWeight());
	// }
}
