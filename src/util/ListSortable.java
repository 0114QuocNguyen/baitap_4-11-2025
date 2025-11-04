package util;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Generic class representing a sortable list of objects.
 * This class stores a collection of comparable objects and provides
 * methods to add, sort, and print them.
 * 
 * @param <E> the type of elements in this list (must be Comparable)
 * 
 * @author Nguyen
 * @version 1.0
 * @since 2025-11-04
 */
public class ListSortable<E extends Comparable<E>> {
    /** The internal list storing the elements */
    private List<E> items;

    /**
     * Constructs a new empty sortable list.
     */
    public ListSortable() {
        this.items = new ArrayList<>();
    }

    /**
     * Adds an item to the list.
     * 
     * @param item the item to add
     */
    public void add(E item) {
        items.add(item);
    }

    /**
     * Adds multiple items to the list.
     * 
     * @param items the items to add
     */
    @SafeVarargs
    public final void addAll(E... items) {
        Collections.addAll(this.items, items);
    }

    /**
     * Gets the item at the specified index.
     * 
     * @param index the index of the item to get
     * @return the item at the specified index
     * @throws IndexOutOfBoundsException if the index is out of range
     */
    public E get(int index) {
        return items.get(index);
    }

    /**
     * Gets the number of items in the list.
     * 
     * @return the size of the list
     */
    public int size() {
        return items.size();
    }

    /**
     * Sorts the list in natural order and prints all items.
     * Items are sorted based on their natural ordering defined by Comparable.
     */
    public void print() {
        Collections.sort(items);
        
        System.out.println("\n" + "=".repeat(65));
        System.out.println("         DANH SÁCH KHÓA LUẬN TỐT NGHIỆP (Đã sắp xếp)");
        System.out.println("=".repeat(65) + "\n");
        
        for (int i = 0; i < items.size(); i++) {
            System.out.println("Thesis #" + (i + 1) + ":");
            System.out.println(items.get(i));
            System.out.println();
        }
        
        System.out.println("=".repeat(65));
        System.out.println("Tổng số khóa luận: " + items.size());
        System.out.println("=".repeat(65) + "\n");
    }

    /**
     * Returns a string representation of the list.
     * 
     * @return a string containing all items in the list
     */
    @Override
    public String toString() {
        return items.toString();
    }
}
