package tsp.hashmap;

public class ListMap<K , V> {
	private ListMap<K,V> next;
	private ListMap<K,V> prev;
	private K key;
	private V value;
	
	public ListMap(K key, V value) {
		super();
		this.next = this;
		this.prev = this;
		this.key = key;
		this.value = value;
	}

	@Override
	public String toString() {
		return "( " + key + ", " + value + ")";
	}
	
	private void append(K key, V value) {
		ListMap<K,V> nouv = new ListMap<>(key, value);
		nouv.next=this.next;
		nouv.prev=this;
		this.next.prev=nouv;
		this.next=nouv;	
	}
	
	public void display() {
		ListMap<K,V> inter=this.next;
		while (inter.key != null) {
			System.out.println(inter.toString());
			inter=inter.next;
		}
	}
	
	private ListMap<K,V> lookupNode(K key){
		ListMap<K,V> inter=this.next;
		while (inter.key != null) {
			if (inter.key.equals(key)) {
				return inter;
			}
			inter=inter.next;
		}
		return null;
	}
	
	public V get(K key) {
		if (this.lookupNode(key)!=null){
			return this.lookupNode(key).value;
		} else {
			return null;
		}
	}
	
	public boolean remove(K key) {
		ListMap<K,V> nouv = this.lookupNode(key); 
		if (nouv!=null){
			nouv.prev.next=nouv.next;
			nouv.next.prev=nouv.prev;
			return true;
		} else {
			return false;
		}
	}
	
	public boolean put(K key, V value) {
		ListMap<K,V> test = this.lookupNode(key); 
		if (test != null) {
			test.value=value;
			return false;
		} else {
			this.append(key, value);
			return true;
		}
	}
}
