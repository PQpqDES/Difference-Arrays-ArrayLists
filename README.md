Arrays and ArrayLists are both tools for storing multiple pieces of related data in order.
An array is a fixed row of numbered slots. When it is created, you need to decide the size up front. That size is permanent. It does not grow or shrink later. The positions are numbered from 0, and each position holds one item of the same type. Arrays are supposed to be simple. If something is removed, everything after it must shift forward. If something is inserted, space has to be made. Nothing happens on its own. Arrays are made to be controlled and predictable. 

An ArrayList is a flexible version of an array. It still stores items in order and still uses numbered positions, but it can grow or shrink as needed. There is no need to commit to a size in advance. When items are added or removed, they are adjusted in the system background. That makes it easier to use, as you do not always know the data's value. However, it stores objects instead of primitive types, which means certain basic types must be wrapped inside object forms. It trades low-level control for convenience.

With arrays, you manage size and movement manually. With ArrayLists, Java manages resizing and shifting for you. 
Summary: Arrays are rigid and efficient. ArrayLists are flexible and adaptive. Both are structured storage systems — just with different levels of control. 

The code in my program shows that arrays use .length and bracket indexing, while ArrayLists use .size() and .get(). The ArrayLists provide built-in methods like remove() and contains(). 
