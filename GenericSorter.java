/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.airlinereservationsystem;

/**
 *
 * @author SATELITE
 */
import java.util.Comparator;
import java.util.List;

/**
 * Utility class with generic sorting (insertion sort) and max methods.
 * Works with any type that implements Comparable (e.g. Flight),
 * or with any type if a Comparator is supplied.
 */
public final class GenericSorter {

    private GenericSorter() { } // utility class: no objects

    // Natural ordering: uses compareTo() of the elements (e.g. Flight.compareTo)
    public static <T extends Comparable<? super T>> void sort(List<T> list) {
        if (list == null) {
            throw new IllegalArgumentException("List cannot be null.");
        }
        sort(list, Comparator.<T>naturalOrder());
    }

    // Custom ordering: any criteria (price, duration, ...) without changing the sort code
    public static <T> void sort(List<T> list, Comparator<? super T> comparator) {
        if (list == null || comparator == null) {
            throw new IllegalArgumentException("List and comparator cannot be null.");
        }
        for (int i = 1; i < list.size(); i++) {
            T current = list.get(i);
            int j = i - 1;
            while (j >= 0 && comparator.compare(list.get(j), current) > 0) {
                list.set(j + 1, list.get(j));
                j--;
            }
            list.set(j + 1, current);
        }
    }

    // Largest element according to natural ordering
    public static <T extends Comparable<? super T>> T max(List<T> list) {
        if (list == null || list.isEmpty()) {
            throw new IllegalArgumentException("List cannot be null or empty.");
        }
        T max = list.get(0);
        for (int i = 1; i < list.size(); i++) {
            if (list.get(i).compareTo(max) > 0) {
                max = list.get(i);
            }
        }
        return max;
    }
}
