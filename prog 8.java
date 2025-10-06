8. Compile & Run Custom Packages from Command Line

project/
   vehicles/Car.java
   vehicles/Bike.java
   test/TestVehicles.java

   javac vehicles/Car.java vehicles/Bike.java test/TestVehicles.java

   java -cp . test.TestVehicles
