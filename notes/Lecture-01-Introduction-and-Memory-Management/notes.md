# Lecture 01

## Topics Covered

- Introduction to Programming
- Memory Management

---

## What is Programming?

Programming is the process of giving instructions to a computer to solve a problem.

---

## Types of programing languages-

1) procedural - specifies a series of well structured steps and       procedures to compose a program. program is written in well structured steps , in a systematic order of steps , function and code.

for example- 1- input first number 
             2- than input second number
             3-than sum these two number
             -- a well structured series of steps

not- 1- input first number 
     2- sum two numbers
     3- take input second number
     --this is not well structured

2) functional- program written in pure functions, original veriables are not modified , new veriables are created at the time of output.
first class functions. (where we can assined a function's veriable name to another function)

example of this is python. now java,c++ and python also follows the properties of procedural lang.

3) object oriented- objects = code + data, it revolves around objects. in this we divide the code in different parts to make it easy to debug , develop and reuse and maintain software. classes and objects are used. objects are instance of class , class give properties to object, for ex- human is a class (humans have a nose , 2 arms , 2 legs ) these are the properties and i "tushar" is an object of it.
 
-- now java , python , c++ follow oops concept.

conclusion - this is wrong to say that one programing language can only be of one type.

---

## Scaler vs Dynamic languages--

-- Scaler- In scaler lang, data Type check happen at compile time (when source is compiling in Machine code)
         - so it might throught error at the compile time bc check happen at compile time.
         - data type must be specifies before use bc check happen at tinme of conversion/translation/compilations, int a=10.
         - take time to write code but give more control, less error


-- Dynamic- in dynamic lang, type check happen at run time (when compilation is complete and program is running)
          - through error at run time.
          -no need to specify datatype, a=10.
          -take less time but might give error at run time.

## Memory managment
 -- this about how the whole computer memory is managed,(in computer science).
 -- lets suppose a=10;
    -here "a" is the reference veriable pointing toword the object "10".
    -"a" (reference veriable) is stored in the stack memory and "10" (the object/actual value) is stored in heap section of memory (these are not external hardware/memory, these are different section of computer's memory)

    for example= there is a guy name "kunal" , if we write-
    name="kunal" , is name is reference veriable in stack memory ponting to the "kunal" ( name is of type/class "human") in heap.

-- multiple reference veriable can point to the same object, and if by any reference veriable the object is changed it will be changed for all other reference veriable.
for ex= a-->10
        b-->10

-- any object with no reference veriable will be swaped away by garbage collaction.
    



 

