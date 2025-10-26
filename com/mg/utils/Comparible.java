

package com.mg.utils;

public interface Comparible<T> {

    public boolean isLessThan(T obj);
    public boolean isLessThanOrEqual(T obj);
    public boolean isGreaterThan(T obj);
    public boolean isGreaterThanOrEqual(T obj);
    public boolean isEqual(T obj);
    
}